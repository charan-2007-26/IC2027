import java.util.ArrayList;

public class task_10 {
    public static void main(String[] args) {
        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");

        System.out.println("Fruits: " + fruits);
        System.out.println("First fruit: " + fruits.get(0));
        System.out.println("Contains Banana: " + fruits.contains("Banana"));

        fruits.set(1, "Mango");
        fruits.remove("Apple");
        System.out.println("Updated fruits: " + fruits);
    }
}
