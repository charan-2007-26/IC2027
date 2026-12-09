package Section_B;

import java.util.Scanner;

public class checkIsArraySorted {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {// time complexity is O(n)
            arr[i] = sc.nextInt();
        }
        int temp=0;
        for (int i = 1; i < arr.length; i++) { // time complexity is O(n)
            if (arr[i]>arr[temp]) {
                temp++;
                continue;
            }else{
                System.out.println("array not is sorted in ascending order. ");
                break;
            }
        }
        if (temp==arr.length-1) {
            System.out.println("array is sorted in ascending order.");
        }
     }
}
