import java.util.PriorityQueue;

public class task_20 {
    public static void main(String[] args) {
        PriorityQueue<Integer> priorities = new PriorityQueue<>();
        priorities.offer(4);
        priorities.offer(1);
        priorities.offer(3);
        priorities.offer(2);

        System.out.println("Processing by priority:");
        while (!priorities.isEmpty()) {
            System.out.println(priorities.poll());
        }
    }
}
