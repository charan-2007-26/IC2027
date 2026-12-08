import java.util.HashSet;

public class task_13 {
    public static void main(String[] args) {
        HashSet<String> visitors = new HashSet<>();
        visitors.add("Avery");
        visitors.add("Jordan");
        visitors.add("Riley");
        visitors.add("Avery");

        System.out.println("Unique visitors: " + visitors);
        System.out.println("Contains Jordan: " + visitors.contains("Jordan"));

        visitors.remove("Riley");
        System.out.println("After removal: " + visitors);
    }
}
