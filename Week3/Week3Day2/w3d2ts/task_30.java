import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class task_30 {
    public static void main(String[] args) {
        List<String> responses = new ArrayList<>();
        responses.add("Yes");
        responses.add("No");
        responses.add("Yes");
        responses.add("Maybe");
        responses.add("No");

        Set<String> uniqueResponses = new HashSet<>(responses);
        List<String> sortedResponses = new ArrayList<>(uniqueResponses);
        Collections.sort(sortedResponses);

        System.out.println("All responses: " + responses);
        System.out.println("Unique sorted responses: " + sortedResponses);
    }
}
