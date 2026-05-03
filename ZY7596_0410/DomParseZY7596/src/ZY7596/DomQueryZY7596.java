package ZY7596;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class DomQueryZY7596 {
    public static void main(String[] args) {
        try {
            // XML beolvasása
            File xmlFile = new File("./src/ZY7596/XMLZY7596.xml");
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            System.out.println();
            System.out.println("Lekérdezések:");
            System.out.println();

            // Lekérdezések
            query1_otCsillagosEttermek(doc);
            query2_etteremRendelesekOsszesitese(doc);
            query3_atlagEletkorVendegek(doc);
            query4_szakacsokBudapestiEtteremben(doc);
            query5_ismetelt_vendegek(doc);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }


    // 1. lekérdezés: 5 csillagos éttermek listázása
    private static void query1_otCsillagosEttermek(Document doc) {
        System.out.println("1. LEKÉRDEZÉS: 5 csillagos éttermek");
        System.out.println("-----------------------------------------------------------");
        NodeList ettermek = doc.getElementsByTagName("Etterem");
        int talalat = 0;
        for (int i = 0; i < ettermek.getLength(); i++) {
            Element etteremItem = (Element) ettermek.item(i);
            String csillag = etteremItem.getElementsByTagName("Csillag").item(0).getTextContent();
            if (csillag.equals("5")) {
                talalat++;
                String nev = etteremItem.getElementsByTagName("Nev").item(0).getTextContent();
                Element cim = (Element) etteremItem.getElementsByTagName("Cim").item(0);
                String varos = cim.getElementsByTagName("Varos").item(0).getTextContent();
                System.out.println("  - " + etteremItem.getAttribute("Ekod")
                        + " | " + nev + " (" + varos + ")");
            }
        }
        System.out.println("Találatok száma: " + talalat);
        System.out.println();
    }


    // 2. lekérdezés: Éttermek összesített bevétele a rendelések alapján.
    private static void query2_etteremRendelesekOsszesitese(Document doc) {
        System.out.println("2. LEKÉRDEZÉS: Éttermek bevétele");
        System.out.println("-----------------------------------------------------------");

        // Ekod -> Étterem név map
        Map<String, String> etteremNevek = new HashMap<>();
        NodeList ettermek = doc.getElementsByTagName("Etterem");
        for (int i = 0; i < ettermek.getLength(); i++) {
            Element etteremItem = (Element) ettermek.item(i);
            String ekod = etteremItem.getAttribute("Ekod");
            String nev = etteremItem.getElementsByTagName("Nev").item(0).getTextContent();
            etteremNevek.put(ekod, nev);
        }

        // Bevétel összesítése (E_V_E = étterem kód)
        Map<String, Integer> bevetelek = new HashMap<>();
        Map<String, Integer> rendelesSzam = new HashMap<>();
        NodeList rendelesek = doc.getElementsByTagName("Rendeles");
        for (int i = 0; i < rendelesek.getLength(); i++) {
            Element rendelesItem = (Element) rendelesek.item(i);
            String ekod = rendelesItem.getAttribute("E_V_E");
            int osszeg = Integer.parseInt(
                    rendelesItem.getElementsByTagName("Osszeg").item(0).getTextContent());
            bevetelek.merge(ekod, osszeg, Integer::sum);
            rendelesSzam.merge(ekod, 1, Integer::sum);
        }

        // Eredmény
        for (Map.Entry<String, String> e : etteremNevek.entrySet()) {
            String ekod = e.getKey();
            int osszesen = bevetelek.getOrDefault(ekod, 0);
            int db = rendelesSzam.getOrDefault(ekod, 0);
            System.out.println("  " + ekod + " - " + e.getValue());
            System.out.println("      Rendelések száma : " + db + " db");
            System.out.println("      Összbevétel      : " + osszesen + " Ft");
        }
        System.out.println();
    }


    // 3. lekérdezés: Vendégek átlagéletkora.
    private static void query3_atlagEletkorVendegek(Document doc) {
        System.out.println("3. LEKÉRDEZÉS: Vendégek átlagéletkora");
        System.out.println("-----------------------------------------------------------");
        NodeList vendegek = doc.getElementsByTagName("Vendeg");
        int osszEletkor = 0;

        for (int i = 0; i < vendegek.getLength(); i++) {
            Element vendegItem = (Element) vendegek.item(i);
            int eletkor = Integer.parseInt(
                    vendegItem.getElementsByTagName("Eletkor").item(0).getTextContent());
            osszEletkor += eletkor;
        }
        double atlag = (double) osszEletkor / vendegek.getLength();
        System.out.printf("  Vendégek száma : %d fő%n", vendegek.getLength());
        System.out.printf("  Átlagéletkor   : %.2f év%n", atlag);
        System.out.println();
    }


    // 4. lekérdezés: Adott városban (Budapest) lévő éttermek szakácsai.
    private static void query4_szakacsokBudapestiEtteremben(Document doc) {
        System.out.println("4. LEKÉRDEZÉS: Budapesti éttermek szakácsai");
        System.out.println("-----------------------------------------------------------");

        // Budapesti éttermek Ekod listája
        List<String> budapestiEkodok = new ArrayList<>();
        Map<String, String> ekodNev = new HashMap<>();
        NodeList ettermek = doc.getElementsByTagName("Etterem");
        for (int i = 0; i < ettermek.getLength(); i++) {
            Element etteremItem = (Element) ettermek.item(i);
            Element cim = (Element) etteremItem.getElementsByTagName("Cim").item(0);
            String varos = cim.getElementsByTagName("Varos").item(0).getTextContent();
            if (varos.equalsIgnoreCase("Budapest")) {
                String ekod = etteremItem.getAttribute("Ekod");
                budapestiEkodok.add(ekod);
                ekodNev.put(ekod, etteremItem.getElementsByTagName("Nev").item(0).getTextContent());
            }
        }

        // Szakácsok szűrése E.SZ alapján
        NodeList szakacsok = doc.getElementsByTagName("Szakacs");
        int talalat = 0;
        for (int i = 0; i < szakacsok.getLength(); i++) {
            Element szakacsItem = (Element) szakacsok.item(i);
            String ekod = szakacsItem.getAttribute("E.SZ");
            if (budapestiEkodok.contains(ekod)) {
                String nev = szakacsItem.getElementsByTagName("Nev").item(0).getTextContent();
                String reszleg = szakacsItem.getElementsByTagName("Reszleg").item(0).getTextContent();
                System.out.println("  " + szakacsItem.getAttribute("SZkod") + " | " + nev
                        + " | " + reszleg + " | " + ekodNev.get(ekod));
                talalat++;
            }
        }
        System.out.println("Budapesti szakácsok száma: " + talalat);
        System.out.println();
    }


    // 5. lekérdezés: Többször rendelt vendégek listája.
    private static void query5_ismetelt_vendegek(Document doc) {
        System.out.println("5. LEKÉRDEZÉS: Többször rendelt vendégek listája");
        System.out.println("-----------------------------------------------------------");

        Map<String, Integer> rendelesPerVendeg = new HashMap<>();
        NodeList rendelesek = doc.getElementsByTagName("Rendeles");
        for (int i = 0; i < rendelesek.getLength(); i++) {
            Element rendelesItem = (Element) rendelesek.item(i);
            String vkod = rendelesItem.getAttribute("E_V_V");
            rendelesPerVendeg.merge(vkod, 1, Integer::sum);
        }

        // Vendég név kikeresése
        Map<String, String> vendegNev = new HashMap<>();
        NodeList vendegek = doc.getElementsByTagName("Vendeg");
        for (int i = 0; i < vendegek.getLength(); i++) {
            Element vendegItem = (Element) vendegek.item(i);
            vendegNev.put(vendegItem.getAttribute("Vkod"),
                    vendegItem.getElementsByTagName("Nev").item(0).getTextContent());
        }

        boolean voltTalalat = false;
        for (Map.Entry<String, Integer> e : rendelesPerVendeg.entrySet()) {
            if (e.getValue() > 1) {
                voltTalalat = true;
                System.out.println("  " + e.getKey() + " | "
                        + vendegNev.get(e.getKey()) + " | rendelések: " + e.getValue() + " db");
            }
        }
        if (!voltTalalat) {
            System.out.println("  Nincs olyan vendég, aki többször rendelt volna.");
        }
        System.out.println();
    }
}
