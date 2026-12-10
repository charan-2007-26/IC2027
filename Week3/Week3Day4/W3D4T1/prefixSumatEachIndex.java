import java.util.Scanner;

public class prefixSumatEachIndex {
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
        
        //prefix sum at each index
        int temp=0;
        for (int i = 0; i < arr.length; i++) {
            if (i<k) {
                temp+=arr[i];
                arr[i]=temp;
            }else if (i==k) {
                temp+=arr[i];
                arr[i]=temp;
                break;
            }
            
        }

        System.out.println("prefix sum up to index K");
       for (int i = 0; i < arr.length; i++) {
         System.out.println(arr[i]+" ");
       }

    }
}
