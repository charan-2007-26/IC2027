package Section_A;

import java.util.Arrays;
import java.util.Scanner;

public class PrintArrayElements {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {//time complexity is O(n)
            arr[i]=sc.nextInt();
        }
       
        System.out.println(Arrays.toString(arr));

    }
}
