package Section_B;

import java.util.Scanner;

public class FindMissingValueInArray {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter array N:");
        int N = sc.nextInt();
        int[] arr = new int[N];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {// time complexity is O(n)
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]==i+1) {
             continue;
            }else{
                System.out.println("Missing Value : "+(i+1));
                break;
            }
        }
    }
    
}
