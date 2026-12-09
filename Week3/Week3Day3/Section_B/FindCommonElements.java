package Section_B;

import java.util.Scanner;

public class FindCommonElements {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter array1 size:");
        int size1 = sc.nextInt();
        int[] arr1 = new int[size1];
        System.out.println("enter elements to the array1:");
        for (int i = 0; i < arr1.length; i++) {// time complexity is O(n)
            arr1[i] = sc.nextInt();
        }
        System.out.println("Enter array2 size:");
        int size2 = sc.nextInt();
        int[] arr2 = new int[size2];
        System.out.println("enter elements to the array2:");
        for (int i = 0; i < arr2.length; i++) {// time complexity is O(n)
            arr2[i] = sc.nextInt();
        }
        System.out.println("Common elements in two arrays :");
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i]==arr2[j]) {
                    System.out.print(arr1[i]+" ");
                    break;
                }else{
                    continue;
                }
            }
        }
    }
}
