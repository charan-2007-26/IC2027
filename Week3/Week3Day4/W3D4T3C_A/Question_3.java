import java.util.Scanner;

public class Question_3 {
    public static double arrayAverage(int[] arr) {
        if (arr.length == 0) {
            return 0.0;
        }

        long sum = 0;
        for (int value : arr) {
            sum += value;
        }
        return (double) sum / arr.length;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        System.out.println(arrayAverage(arr));
        scanner.close();
    }
}
