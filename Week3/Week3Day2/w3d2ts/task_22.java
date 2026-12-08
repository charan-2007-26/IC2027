import java.util.ArrayDeque;
import java.util.Deque;

public class task_22 {
    public static void main(String[] args) {
        Deque<String> bookStack = new ArrayDeque<>();
        bookStack.push("Math");
        bookStack.push("Science");
        bookStack.push("History");

        System.out.println("Top book: " + bookStack.peek());
        while (!bookStack.isEmpty()) {
            System.out.println("Taking out: " + bookStack.pop());
        }
    }
}
