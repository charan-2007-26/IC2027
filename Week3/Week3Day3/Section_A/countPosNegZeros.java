package Section_A;

import java.util.Scanner;

public class countPosNegZeros {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter array size:");
        int size=sc.nextInt();
        int[] arr=new int[size];
        System.out.println("enter elements to the array:");
        for (int i = 0; i < arr.length; i++) {//time complexity is O(n)
            arr[i]=sc.nextInt();
        
        }
       int positive=0;
       int negative=0;
       int zeros=0;
        for (int i = 0; i < arr.length; i++) {
           if (arr[i]>0) {
            positive++;
           }else if (arr[i]<0) {
            negative++;
           }else{
            zeros++;
           }
        }
        System.out.println("positive elements : "+positive+"\n Negative Elements : "+negative+"\nZero Elements : "+zeros);
}
}
