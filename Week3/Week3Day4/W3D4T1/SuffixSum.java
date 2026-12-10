import java.util.Scanner;

public class SuffixSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array :");
        int size=sc.nextInt();
        int []arr=new int[size];
        System.out.println("Enter elements to the array:");
        for (int i = 0; i < arr.length; i++) { //time complexity O(n)
            arr[i]=sc.nextInt();
        } 
        //Suffix Sum
        int Suffix=0;
        for (int i = arr.length-1; i >= 0; i--) {
            Suffix+=arr[i];
            arr[i]=Suffix;
        }
          System.out.println("Suffix Sum");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
