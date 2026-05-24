package ZY7596;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JSONWriteZY7596 {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("./src/ZY7596/orarendZY7596.json")) {
            JSONParser jsonParser = new JSONParser();
            Object rootStructure = jsonParser.parse(reader);

            System.out.println("-- Teljes JSON fájl tartalma --");
            System.out.println();
            traverseJSON(rootStructure, 0, "ROOT");

            try (FileWriter file = new FileWriter("./src/ZY7596/orarendZY75961.json")) {
                if (rootStructure instanceof JSONObject) {
                    file.write(((JSONObject) rootStructure).toJSONString());
                } else if (rootStructure instanceof JSONArray) {
                    file.write(((JSONArray) rootStructure).toJSONString());
                }
                file.flush();
            }

            System.out.println();
            System.out.println("--- Mentés kész ---");
            System.out.println("Kimeneti fájl: orarendZY75961.json");

        } catch (org.json.simple.parser.ParseException e) {
            System.err.println("Hibás JSON formátum! Ellenőrizze a fájl tartalmát: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("Fájlkezelési hiba! Nem sikerült beolvasni vagy menteni a fájlt: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Általános hiba történt: " + e.getMessage());
            e.printStackTrace();
        }
    }


    private static void traverseJSON(Object jsonElement, int depth, String keyName) {
        if (jsonElement == null) return;

        String ind = indent(depth);

        if (jsonElement instanceof JSONObject) {
            JSONObject jsonObject = (JSONObject) jsonElement;
            System.out.println(ind + "[OBJECT] Key: \"" + keyName + "\" {");

            for (Object key : jsonObject.keySet()) {
                Object value = jsonObject.get(key);
                traverseJSON(value, depth + 1, key.toString());
            }

            System.out.println(ind + "}");

        } else if (jsonElement instanceof JSONArray) {
            JSONArray jsonArray = (JSONArray) jsonElement;
            System.out.println(ind + "[ARRAY] Key: \"" + keyName + "\" [ size=" + jsonArray.size() + " ]");

            for (int i = 0; i < jsonArray.size(); i++) {
                traverseJSON(jsonArray.get(i), depth + 1, "Index: " + i);
            }

        } else {
            System.out.println(ind + "[VALUE] " + keyName + " = \"" + jsonElement + "\"");
        }
    }

    private static String indent(int depth) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            sb.append("  ");
        }
        return sb.toString();
    }
}
