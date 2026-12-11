import java.util.LinkedHashSet;
import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        LinkedHashSet<Integer> unique = new LinkedHashSet<>();
        for (int i = 0; i < n; i++) {
            unique.add(scanner.nextInt());
        }

        boolean first = true;
        for (int value : unique) {
            if (!first) {
                System.out.print(" ");
            }
            System.out.print(value);
            first = false;
        }
        System.out.println();

        scanner.close();
    }
}
