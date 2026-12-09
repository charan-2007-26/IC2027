package Section_B;

import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {// time complexity is O(n)
            arr[i] = sc.nextInt();
        }
        System.out.println("Removing duplicate elements and displaying unique elements:");
        for (int i = 0; i < arr.length; i++) {
            boolean isDuplicate = false;

            // Check if arr[i] already appeared earlier in the array
            for (int j = 0; j < i; j++) {
                if (arr[i] == arr[j]) {
                    isDuplicate = true;
                    break;
                }
            }

            // Only print if it was NOT seen before
            if (!isDuplicate) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
