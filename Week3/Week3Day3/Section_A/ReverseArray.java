package Section_A;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {//time complexity is O(n)
            arr[i]=sc.nextInt();
        
        }
         for (int i = arr.length-1; i >=0; i--) {//time complexity is O(n)
            System.out.print(arr[i]+" ");
        
        }
        
        
}
}
