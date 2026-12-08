import java.util.HashMap;
import java.util.Map;

public class task_25 {
    public static void main(String[] args) {
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("Pencils", 12);
        inventory.put("Notebooks", 5);
        inventory.put("Erasers", 8);

        inventory.put("Pencils", inventory.get("Pencils") + 3);
        inventory.putIfAbsent("Markers", 6);

        for (Map.Entry<String, Integer> item : inventory.entrySet()) {
            System.out.println(item.getKey() + ": " + item.getValue());
        }
    }
}
