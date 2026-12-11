import java.util.Scanner;

public class SecondSmallestElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        if (n < 2) {
            System.out.println("Second smallest element does not exist");
       
        }

        int smallest = array[0];
        int secondSmallest = Integer.MAX_VALUE;
        boolean foundSecondSmallest = false;

        for (int value : array) {
            if (value < smallest) {
                secondSmallest = smallest;
                smallest = value;
                foundSecondSmallest = true;
            } else if (value < secondSmallest && value != smallest) {
                secondSmallest = value;
                foundSecondSmallest = true;
            }
        }

        if (!foundSecondSmallest) {
            System.out.println("Second smallest distinct element does not exist");
        } else {
            System.out.println(secondSmallest);
        }

        scanner.close();
    }
}
