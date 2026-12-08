import java.util.LinkedHashSet;

public class task_18 {
    public static void main(String[] args) {
        LinkedHashSet<String> colors = new LinkedHashSet<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Green");

        System.out.println("Colors in insertion order: " + colors);
        colors.remove("Green");
        System.out.println("After removal: " + colors);
    }
}
