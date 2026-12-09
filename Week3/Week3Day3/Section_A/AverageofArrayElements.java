package Section_A;

import java.util.Scanner;

public class AverageofArrayElements {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int sum=0;
        int[] arr=new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {//time complexity is O(n)
            arr[i]=sc.nextInt();
            sum+=arr[i];
        }
      System.out.println("Average of array elements : "+(sum/arr.length));
    }
}
