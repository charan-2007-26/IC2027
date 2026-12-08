import java.util.ArrayDeque;
import java.util.Deque;

public class task_21 {
    public static void main(String[] args) {
        Deque<String> browserHistory = new ArrayDeque<>();
        browserHistory.addLast("example.com");
        browserHistory.addLast("java.com");
        browserHistory.addLast("docs.oracle.com");

        System.out.println("Current page: " + browserHistory.peekLast());
        System.out.println("Back to: " + browserHistory.removeLast());
        System.out.println("Current page: " + browserHistory.peekLast());
    }
}
