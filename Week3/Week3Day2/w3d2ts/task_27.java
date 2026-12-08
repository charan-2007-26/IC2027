import java.util.LinkedHashMap;
import java.util.Map;

public class task_27 {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> studentNames = new LinkedHashMap<>();
        studentNames.put(101, "Alex");
        studentNames.put(102, "Bailey");
        studentNames.put(103, "Casey");

        System.out.println("Students in insertion order:");
        for (Map.Entry<Integer, String> student : studentNames.entrySet()) {
            System.out.println(student.getKey() + " -> " + student.getValue());
        }
    }
}
