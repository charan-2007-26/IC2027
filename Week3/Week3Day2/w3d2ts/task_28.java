import java.util.HashMap;
import java.util.Map;

public class task_28 {
    public static void main(String[] args) {
        String sentence = "java collections make java programs useful";
        Map<String, Integer> wordCounts = new HashMap<>();

        for (String word : sentence.split(" ")) {
            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
        }

        System.out.println("Word counts: " + wordCounts);
    }
}
