import java.util.Scanner;

public class suffixSumatEachIndex {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array :");
        int size=sc.nextInt();
        int []arr=new int[size];
        System.out.println("Enter elements to the array:");
        for (int i = 0; i < arr.length; i++) { //time complexity O(n)
            arr[i]=sc.nextInt();
        } 
        System.out.println("Enter k Value to calculate the prefix sum up to index K.");
        int k=sc.nextInt();
        
        //calculate the suffix sum starting from index K.
        int suffix=arr.length;
        for (int i =; i < arr.length; i++) {
            if () {
                
            }
        }
       

        System.out.println("prefix sum up to index K");
       for (int i = 0; i < arr.length; i++) {
         System.out.println(arr[i]+" ");
       }

    }
}

