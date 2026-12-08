import java.util.LinkedList;

public class task_12 {
    public static void main(String[] args) {
        LinkedList<String> tasks = new LinkedList<>();
        tasks.add("Study");
        tasks.add("Exercise");
        tasks.addFirst("Wake up");
        tasks.addLast("Sleep");

        System.out.println("Tasks: " + tasks);
        System.out.println("First task: " + tasks.getFirst());
        System.out.println("Last task: " + tasks.getLast());

        tasks.removeFirst();
        System.out.println("After removing the first task: " + tasks);
    }
}
