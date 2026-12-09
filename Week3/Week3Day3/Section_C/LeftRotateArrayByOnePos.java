package Section_C;

import java.util.Scanner;

public class LeftRotateArrayByOnePos {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter array1 size:");
        int size1 = sc.nextInt();
        int[] arr1 = new int[size1];
        System.out.println("enter elements to the array1:");
        for (int i = 0; i < arr1.length; i++) {// time complexity is O(n)
            arr1[i] = sc.nextInt();
        }
        int n=0;
        int temp=arr1[0];
        for (int i = 0; i < arr1.length; i++) {// time complexity is O(n)
            if (n < arr1.length-1) {
                arr1[i]=arr1[i+1];
                n++;
            }else{
                arr1[i]=temp;
                
            }
        }
        for (int i = 0; i < arr1.length; i++) {// time complexity is O(n)
            System.out.print(arr1[i]+" ");
        }
        
    }
}
