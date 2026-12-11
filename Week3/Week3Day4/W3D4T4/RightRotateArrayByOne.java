import java.util.Scanner;

public class RightRotateArrayByOne {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        if (n > 1) {
            int last = array[n - 1];
            for (int i = n - 1; i > 0; i--) {
                array[i] = array[i - 1];
            }
            array[0] = last;
        }

        printArray(array);
        scanner.close();
    }

    private static void printArray(int[] array) {
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(array[i]);
        }
        System.out.println();
    }
}
