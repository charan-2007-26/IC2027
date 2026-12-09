package Section_A;

import java.util.Arrays;
import java.util.Scanner;

public class LargestElementinArray {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {//time complexity is O(n)
            arr[i]=sc.nextInt();
        
        }
 int max = arr[0]; // Assumes size > 0
for (int i = 1; i < arr.length; i++) {//time complexity is O(n)
    if (arr[i] > max) {
        max = arr[i];
    }
}
System.out.println("Largest element: " + max);

        
}
}
