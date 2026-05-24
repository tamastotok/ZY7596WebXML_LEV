package ZY7596;

import java.io.FileReader;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JSONReadZY7596 {
    public static void main(String[] args) {

        try (FileReader reader = new FileReader("./src/ZY7596/orarendZY7596.json")) {
            JSONParser jsonParser = new JSONParser();

            Object obj = jsonParser.parse(reader);
            JSONArray orarend;

            if (obj instanceof JSONArray) {
                orarend = (JSONArray) obj;
            } else if (obj instanceof JSONObject) {
                JSONObject jsonObject = (JSONObject) obj;
                orarend = (JSONArray) jsonObject.get("ora");
            } else {
                System.out.println("Ismeretlen JSON formátum!");
                return;
            }

            System.out.println("ÓRAREND ZY7596");

            if (orarend != null) {
                for (int i = 0; i < orarend.size(); i++) {
                    JSONObject ora = (JSONObject) orarend.get(i);

                    System.out.println("----------------------------------------");
                    System.out.println("ID: " + ora.get("_id"));
                    System.out.println("Típus: " + ora.get("_tipus"));
                    System.out.println("Kurzus: " + ora.get("kurzus"));


                    JSONObject time = (JSONObject) ora.get("idopont");
                    if (time != null) {
                        System.out.println("Időpont: " + time.get("nap") + " " + time.get("tol") + "-" + time.get("ig"));
                    } else {
                        System.out.println("Időpont: Nincs megadva");
                    }

                    System.out.println("Helyszín: " + ora.get("helyszin"));
                    System.out.println("Oktató: " + ora.get("oktato"));
                    System.out.println("Szak: " + ora.get("szak"));
                }
            } else {
                System.out.println("Nem találhatóak óra adatok a JSON-ben.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}