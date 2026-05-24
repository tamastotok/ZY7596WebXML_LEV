package ZY7596;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathException;
import javax.xml.xpath.XPathFactory;

import java.io.IOException;

public class xPathZY7596 {
    public static void main(String[] args) {
        try {
            DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder documentBuilder = documentBuilderFactory.newDocumentBuilder();

            Document document = documentBuilder.parse("./src/ZY7596/studentZY7596.xml");

            document.getDocumentElement().normalize();
            XPath xPath = XPathFactory.newInstance().newXPath();

            String neptunkod = "/class/hallgato";

            /*
            1. Összes student (hallgato) elem, amely a class gyermekei:
            neptunkod = "/class/hallgato";

            2. Az a student (hallgato) elem, amely rendelkezik 'id' attribútummal és értéke "02":
            neptunkod = "/class/hallgato[@id='02']";

            3. Összes student (hallgato) elem, függetlenül attól, hol vannak a dokumentumban:
            neptunkod = "//hallgato";

            4. A második student (hallgato) elem, amely a class root element gyermeke:
            neptunkod = "/class/hallgato[2]";

            5. Az utolsó student (hallgato) elem, amely a class root element gyermeke:
            neptunkod = "/class/hallgato[last()]";

            6. Az utolsó előtti student (hallgato) elem, amely a class root element gyermeke:
            neptunkod = "/class/hallgato[last()-1]";

            7. Az első két student (hallgato) elem, amelyek a root element gyermekei:
            neptunkod = "/class/hallgato[position() <= 2]";
            */

            System.out.println("\n--- Lekérdezések ---");

            NodeList nodeList = (NodeList) xPath.compile(neptunkod).evaluate(document, XPathConstants.NODESET);

            for (int i = 0; i < nodeList.getLength(); i++) {

                Node node = nodeList.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE && node.getNodeName().equals("hallgato")) {

                    Element element = (Element) node;

                    System.out.println("\nAktuális elem: " + node.getNodeName());
                    System.out.println("Hallgató id: " + element.getAttribute("id"));
                    System.out.println("Keresztnév: " + element.getElementsByTagName("keresztnev").item(0).getTextContent());
                    System.out.println("Vezetéknév: " + element.getElementsByTagName("vezeteknev").item(0).getTextContent());
                    System.out.println("Becenév: " + element.getElementsByTagName("becenev").item(0).getTextContent());
                    System.out.println("Kor: " + element.getElementsByTagName("kor").item(0).getTextContent());
                }
            }

        } catch (ParserConfigurationException | SAXException | IOException | XPathException e) {
            e.printStackTrace();
        }
    }
}
