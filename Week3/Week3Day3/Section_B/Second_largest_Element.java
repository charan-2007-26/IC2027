package Section_B;
import java.util.Scanner;

public class Second_largest_Element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {// time complexity is O(n)
            arr[i] = sc.nextInt();

        }
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > largest) {
                // Current largest becomes secondLargest before updating largest
                secondLargest = largest;
                largest = arr[i];
            } else if (arr[i] > secondLargest && arr[i] != largest) {
                // Update secondLargest only if it's smaller than largest (handles duplicates)
                secondLargest = arr[i];
            }
        }

        if (secondLargest == Integer.MIN_VALUE) {
            System.out.println("No second largest element (all elements are equal).");
        } else {
            System.out.println("Second largest element: " + secondLargest);
        }

    }
}
