import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class FrequencyOfEachElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        LinkedHashMap<Integer, Integer> frequency = new LinkedHashMap<>();
        for (int i = 0; i < n; i++) {
            int value = scanner.nextInt();
            frequency.put(value, frequency.getOrDefault(value, 0) + 1);
        }

        for (Map.Entry<Integer, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        scanner.close();
    }
}
