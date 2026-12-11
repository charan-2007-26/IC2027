import java.util.Scanner;

public class RotateArrayByKPositions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }
        int k = scanner.nextInt();

        if (n > 0) {
            k %= n;
            if (k < 0) {
                k += n;
            }

            int[] rotated = new int[n];
            for (int i = 0; i < n; i++) {
                rotated[i] = array[(i + k) % n];
            }
            array = rotated;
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
