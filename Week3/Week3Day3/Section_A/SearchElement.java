package Section_A;

import java.util.Arrays;
import java.util.Scanner;

public class SearchElement {
      public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {//time complexity is O(n)
            arr[i]=sc.nextInt();
        
        }
        System.out.println("Enter a value to search :");
        int val=sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
            if (val==arr[i]) {
                System.out.println("Found");
                break;
            }else{
                continue;
            }
        }
        
}
}
