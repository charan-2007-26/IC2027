import java.util.ArrayList;
import java.util.Collections;

public class task_11 {
    public static void main(String[] args) {
        ArrayList<Integer> scores = new ArrayList<>();
        scores.add(78);
        scores.add(92);
        scores.add(65);
        scores.add(84);

        Collections.sort(scores);
        System.out.println("Ascending: " + scores);

        Collections.reverse(scores);
        System.out.println("Descending: " + scores);
        System.out.println("Highest score: " + Collections.max(scores));
    }
}
