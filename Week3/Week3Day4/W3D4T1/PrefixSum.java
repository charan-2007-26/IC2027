package W3D4T1;

import java.util.Scanner;

public class PrefixSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array :");
        int size=sc.nextInt();
        int []arr=new int[size];
        System.out.println("Enter elements to the array:");
        for (int i = 0; i < arr.length; i++) { //time complexity O(n)
            arr[i]=sc.nextInt();
        } 
        //prefix sum of the array
        int temp=0;
        for (int i = 0; i < arr.length; i++) {//time complexity O(n)
            temp=temp+arr[i];
            arr[i]=temp;
        }
        
        System.out.println("Prefix Sum :");//time complexity O(n)
        for (int i : arr) {
            System.out.print(i+" ");
        }
    }
    
}
