package Section_B;

import java.util.Scanner;

public class MoveZerosToEnd {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {// time complexity is O(n)
            arr[i] = sc.nextInt();
        }
         int move=0;
         for (int i = 0; i < arr.length; i++) {
            if (arr[i]!=0) {
                arr[move]=arr[i];
                move++;
                 }
         }
       while (move<arr.length) {
         arr[move]=0;
         move++;
       }
       for (int i = 0; i < arr.length; i++) {
        System.out.print(arr[i]+" ");
       }
    }
}
