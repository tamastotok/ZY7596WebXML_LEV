package ZY7596;

import java.io.File;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class ZY7596DomRead {
    public static void main(String[] args) {
        try {
            // Fájl betöltése
            File xmlFile = new File("./src/ZY7596/XMLZY7596.xml");

            // DocumentBuilderFactory és DocumentBuilder létrehozása
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();

            // Dokumentum parsolása - DOM fa építése
            Document doc = builder.parse(xmlFile);
            doc.getDocumentElement().normalize();

            // Gyökérelem kiíratása
            System.out.println();
            System.out.println("Gyökérelem: " + doc.getDocumentElement().getNodeName());
            System.out.println();

            // Az összes entitás típus feldolgozása
            printEttermek(doc);
            printFoszakacsok(doc);
            printSzakacsok(doc);
            printGyakornokok(doc);
            printVendegek(doc);
            printRendelesek(doc);

            System.out.println();
            System.out.println(" Az adatok feldolgozása befejeződött.");
            System.out.println();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Éttermek
    private static void printEttermek(Document doc) {
        NodeList list = doc.getElementsByTagName("Etterem");
        System.out.println("--- ÉTTERMEK (" + list.getLength() + " db) ---");
        for (int i = 0; i < list.getLength(); i++) {
            Node node = list.item(i);
            if (node.getNodeType() == Node.ELEMENT_NODE) {
                Element ettermek = (Element) node;
                Element cim = (Element) ettermek.getElementsByTagName("Cim").item(0);
                System.out.println("  Étterem #" + (i + 1));
                System.out.println("    Ekod    : " + ettermek.getAttribute("Ekod"));
                System.out.println("    Név     : " + getTagText(ettermek, "Nev"));
                System.out.println("    Cím     : " + getTagText(cim, "Varos") + ", "
                        + getTagText(cim, "Utca") + " " + getTagText(cim, "Hsz"));
                System.out.println("    Csillag : " + getTagText(ettermek, "Csillag"));
                System.out.println();
            }
        }
    }

    // Főszakácsok
    private static void printFoszakacsok(Document doc) {
        NodeList list = doc.getElementsByTagName("Foszakacs");
        System.out.println("--- FŐSZAKÁCSOK (" + list.getLength() + " db) ---");
        for (int i = 0; i < list.getLength(); i++) {
            Element foszakacsok = (Element) list.item(i);
            System.out.println("  Főszakács #" + (i + 1));
            System.out.println("    Fkod        : " + foszakacsok.getAttribute("Fkod"));
            System.out.println("    E.F (FK)    : " + foszakacsok.getAttribute("E.F"));
            System.out.println("    Név         : " + getTagText(foszakacsok, "Nev"));
            System.out.println("    Életkor     : " + getTagText(foszakacsok, "Eletkor"));
            System.out.print("    Végzettségek: ");
            NodeList vegList = foszakacsok.getElementsByTagName("Vegzettseg");
            for (int j = 0; j < vegList.getLength(); j++) {
                System.out.print(vegList.item(j).getTextContent());
                if (j < vegList.getLength() - 1) System.out.print(", ");
            }
            System.out.println();
            System.out.println();
        }
    }

    // Szakácsok
    private static void printSzakacsok(Document doc) {
        NodeList list = doc.getElementsByTagName("Szakacs");
        System.out.println("--- SZAKÁCSOK (" + list.getLength() + " db) ---");
        for (int i = 0; i < list.getLength(); i++) {
            Element szakacsok = (Element) list.item(i);
            System.out.println("  Szakács #" + (i + 1));
            System.out.println("    SZkod       : " + szakacsok.getAttribute("SZkod"));
            System.out.println("    E.SZ (FK)   : " + szakacsok.getAttribute("E.SZ"));
            System.out.println("    Név         : " + getTagText(szakacsok, "Nev"));
            System.out.println("    Részleg     : " + getTagText(szakacsok, "Reszleg"));
            System.out.print("    Végzettségek: ");
            NodeList vegList = szakacsok.getElementsByTagName("Vegzettseg");
            for (int j = 0; j < vegList.getLength(); j++) {
                System.out.print(vegList.item(j).getTextContent());
                if (j < vegList.getLength() - 1) System.out.print(", ");
            }
            System.out.println();
            System.out.println();
        }
    }

    // Gyakornokok
    private static void printGyakornokok(Document doc) {
        NodeList list = doc.getElementsByTagName("Gyakornok");
        System.out.println("--- GYAKORNOKOK (" + list.getLength() + " db) ---");
        for (int i = 0; i < list.getLength(); i++) {
            Element gyakornokok = (Element) list.item(i);
            Element gyakorlat = (Element) gyakornokok.getElementsByTagName("Gyakorlat").item(0);
            System.out.println("  Gyakornok #" + (i + 1));
            System.out.println("    GYkod       : " + gyakornokok.getAttribute("GYkod"));
            System.out.println("    E.GY (FK)   : " + gyakornokok.getAttribute("E.GY"));
            System.out.println("    Név         : " + getTagText(gyakornokok, "Nev"));
            System.out.println("    Gyakorlat   : "
                    + getTagText(gyakorlat, "Kezdete") + " - "
                    + getTagText(gyakorlat, "Idotartama") + " hónap");
            System.out.print("    Műszakok    : ");
            NodeList mList = gyakornokok.getElementsByTagName("Muszak");
            for (int j = 0; j < mList.getLength(); j++) {
                System.out.print(mList.item(j).getTextContent());
                if (j < mList.getLength() - 1) System.out.print(", ");
            }
            System.out.println();
            System.out.println();
        }
    }

    // Vendégek
    private static void printVendegek(Document doc) {
        NodeList list = doc.getElementsByTagName("Vendeg");
        System.out.println("--- VENDÉGEK (" + list.getLength() + " db) ---");
        for (int i = 0; i < list.getLength(); i++) {
            Element vendegek = (Element) list.item(i);
            Element cim = (Element) vendegek.getElementsByTagName("Cim").item(0);
            System.out.println("  Vendég #" + (i + 1));
            System.out.println("    Vkod        : " + vendegek.getAttribute("Vkod"));
            System.out.println("    E_V_V (FK)  : " + vendegek.getAttribute("E_V_V"));
            System.out.println("    Név         : " + getTagText(vendegek, "Nev"));
            System.out.println("    Életkor     : " + getTagText(vendegek, "Eletkor"));
            System.out.println("    Cím         : " + getTagText(cim, "Varos") + ", "
                    + getTagText(cim, "Utca") + " " + getTagText(cim, "Hsz"));
            System.out.println();
        }
    }

    // Rendelések
    private static void printRendelesek(Document doc) {
        NodeList list = doc.getElementsByTagName("Rendeles");
        System.out.println("--- RENDELÉSEK (" + list.getLength() + " db) ---");
        for (int i = 0; i < list.getLength(); i++) {
            Element rendelesek = (Element) list.item(i);
            System.out.println("  Rendelés #" + (i + 1));
            System.out.println("    E_V_V (FK)  : " + rendelesek.getAttribute("E_V_V"));
            System.out.println("    E_V_E (FK)  : " + rendelesek.getAttribute("E_V_E"));
            System.out.println("    Összeg      : " + getTagText(rendelesek, "Osszeg") + " Ft");
            System.out.println("    Étel        : " + getTagText(rendelesek, "Etel"));
            System.out.println();
        }
    }

    // Segédmetódus: egy adott elem szöveges tartalmának lekérdezése
    private static String getTagText(Element parent, String tagName) {
        NodeList nl = parent.getElementsByTagName(tagName);
        if (nl.getLength() > 0) {
            return nl.item(0).getTextContent();
        }
        return "";
    }
}
