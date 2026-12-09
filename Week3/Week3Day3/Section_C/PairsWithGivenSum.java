package Section_C;

import java.util.Scanner;

public class PairsWithGivenSum {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter array1 size:");
        int size1 = sc.nextInt();
        int[] arr1 = new int[size1];
        System.out.println("enter elements to the array1:");
        for (int i = 0; i < arr1.length; i++) {// time complexity is O(n)
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter Target : ");
        int Target=sc.nextInt();
        for (int i = 0; i < arr1.length; i++) {// time complexity is O(n2)
            for (int j = 0; j < arr1.length; j++) {
                if (arr1[i]+arr1[j]==Target) {
                    System.out.println("Pairs : "+arr1[i]+","+arr1[j]);
                }
            }
        }


    
    }
}
