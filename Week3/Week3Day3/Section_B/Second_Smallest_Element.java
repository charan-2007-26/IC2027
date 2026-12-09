package Section_B;

import java.util.Scanner;

public class Second_Smallest_Element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size:");
        int size = sc.nextInt();
        int[] arr = new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {// time complexity is O(n)
            arr[i] = sc.nextInt();
        }

        int Smallest = Integer.MAX_VALUE;
        int SecondSmallest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (Smallest > arr[i]) {
                SecondSmallest = Smallest;
                Smallest = arr[i];
            } else if (SecondSmallest > arr[i] && Smallest != arr[i]) {
                SecondSmallest = arr[i];
            }
        }
        if (SecondSmallest==Integer.MAX_VALUE) {
            System.out.println("all the array  having same numbers or zeros");
        }else
        {
            System.out.println("Second Smallest element : "+SecondSmallest );

        }

    }
}
