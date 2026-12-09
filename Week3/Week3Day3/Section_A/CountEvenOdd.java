package Section_A;

import java.util.Scanner;

public class CountEvenOdd {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int evenCount=0;
        int oddCount=0;
        int[] arr=new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {//time complexity is O(n)
            arr[i]=sc.nextInt();
           
        }
        for (int i = 0; i < arr.length; i++) {//time complexity is O(n)
           if (arr[i]%2==0) {
            evenCount++;
           }else{
            oddCount++;
           }
        }
      System.out.println("Even count : "+evenCount+"\nOdd Count :"+oddCount );
    }
}
