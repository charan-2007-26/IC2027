package Section_C;

import java.util.Scanner;

public class RightRotateArraybyKPos {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter array1 size:");
        int size1 = sc.nextInt();
        int[] arr1 = new int[size1];
        System.out.println("enter elements to the array1:");
        for (int i = 0; i < arr1.length; i++) {// time complexity is O(n)
            arr1[i] = sc.nextInt();
        }
         System.out.println("enter k positions:");
        int k = sc.nextInt();

        if (size1 > 0) {
            k = k % size1;
            for (int r = 0; r < k; r++) { // time complexity is O(n)
                int temp = arr1[arr1.length - 1];
                for (int i = arr1.length - 1; i > 0; i--) {
                    arr1[i] = arr1[i - 1];
                }
                arr1[0] = temp;
            }
        }
        System.out.println("Right Rotate Array by K Positions:");
        for (int i = 0; i < arr1.length; i++) {// time complexity is O(n)
            System.out.print(arr1[i]+" ");
        }
        
    }
}
