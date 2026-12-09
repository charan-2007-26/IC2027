package Section_B;

import java.util.Scanner;

public class DuplicateElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {// time complexity is O(n)
            arr[i] = sc.nextInt();
        }
        System.out.println("Duplicate Elements :");
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i]==arr[j]) {
                    System.out.print(arr[i]+" ");
                   break;
                }
            }
            
        }

    }
}
