import java.util.Map;
import java.util.TreeMap;

public class task_26 {
    public static void main(String[] args) {
        TreeMap<String, String> capitals = new TreeMap<>();
        capitals.put("Japan", "Tokyo");
        capitals.put("Canada", "Ottawa");
        capitals.put("Brazil", "Brasilia");

        System.out.println("Capitals sorted by country: " + capitals);
        System.out.println("First country: " + capitals.firstKey());

        for (Map.Entry<String, String> entry : capitals.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
