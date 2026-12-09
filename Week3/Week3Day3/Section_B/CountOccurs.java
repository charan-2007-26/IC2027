package Section_B;

import java.util.Scanner;

public class CountOccurs {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {// time complexity is O(n)
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter a number to count it occurance:");
        int num=sc.nextInt();
        int count=0;
        for (int  i = 0; i < arr.length; i++) {// time complexity is O(n)
            if (arr[i]==num) {
                count++;
            }
        }
        System.out.println(num+" has occured "+count +" times");
    }
}
