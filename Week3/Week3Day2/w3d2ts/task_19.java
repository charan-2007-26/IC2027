import java.util.LinkedList;
import java.util.Queue;

public class task_19 {
    public static void main(String[] args) {
        Queue<String> printQueue = new LinkedList<>();
        printQueue.offer("Report.pdf");
        printQueue.offer("Photo.png");
        printQueue.offer("Notes.txt");

        System.out.println("Next document: " + printQueue.peek());
        while (!printQueue.isEmpty()) {
            System.out.println("Printing: " + printQueue.poll());
        }
    }
}
