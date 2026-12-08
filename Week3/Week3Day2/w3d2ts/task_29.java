import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class task_29 {
    public static void main(String[] args) {
        Map<String, List<String>> courses = new TreeMap<>();
        courses.computeIfAbsent("Math", key -> new ArrayList<>()).add("Alex");
        courses.computeIfAbsent("Science", key -> new ArrayList<>()).add("Bailey");
        courses.computeIfAbsent("Math", key -> new ArrayList<>()).add("Casey");

        for (Map.Entry<String, List<String>> course : courses.entrySet()) {
            System.out.println(course.getKey() + ": " + course.getValue());
        }
    }
}
