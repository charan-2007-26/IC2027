import java.util.TreeSet;

public class task_14 {
    public static void main(String[] args) {
        TreeSet<Integer> numbers = new TreeSet<>();
        numbers.add(40);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        System.out.println("Sorted numbers: " + numbers);
        System.out.println("Smallest number: " + numbers.first());
        System.out.println("Largest number: " + numbers.last());
        System.out.println("Numbers below 30: " + numbers.headSet(30));
    }
}
