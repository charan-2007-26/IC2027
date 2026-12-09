package Section_A;

import java.util.Scanner;

public class copyArray {
        public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {//time complexity is O(n)
            arr[i]=sc.nextInt();
        
        }int[] arr2=new int[size];
         for (int i = 0; i < arr2.length; i++) {//time complexity is O(n)
            arr2[i]=arr[i];
        
        }
         for (int i = 0; i < arr2.length; i++) {//time complexity is O(n)
           System.out.print(arr2[i]+" ");
        
        }
        
        
}
}
