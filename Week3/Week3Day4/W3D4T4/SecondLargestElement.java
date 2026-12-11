import java.util.Scanner;

public class SecondLargestElement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        if (n < 2) {
            System.out.println("Second largest element does not exist");
            
        }

        int largest = array[0];
        int secondLargest = Integer.MIN_VALUE;
        boolean foundSecondLargest = false;

        for (int value : array) {
            if (value > largest) {
                secondLargest = largest;
                largest = value;
                foundSecondLargest = true;
            } else if (value > secondLargest && value != largest) {
                secondLargest = value;
                foundSecondLargest = true;
            }
        }

        if (!foundSecondLargest) {
            System.out.println("Second largest distinct element does not exist");
        } else {
            System.out.println(secondLargest);
        }

        scanner.close();
    }
}
