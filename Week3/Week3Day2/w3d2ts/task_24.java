import java.util.ArrayList;
import java.util.Collections;

public class task_24 {
    public static void main(String[] args) {
        ArrayList<String> animals = new ArrayList<>();
        animals.add("Zebra");
        animals.add("Cat");
        animals.add("Dog");

        Collections.sort(animals);
        System.out.println("Sorted animals: " + animals);
        System.out.println("Index of Dog: " + Collections.binarySearch(animals, "Dog"));

        Collections.swap(animals, 0, 2);
        System.out.println("After swapping: " + animals);
    }
}
