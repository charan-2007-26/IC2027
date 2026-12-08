package part_1;

import java.util.Scanner;

public class SumOfNum {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter range number to print numbers:");
        int N=sc.nextInt();
        int tot=0;
        for (int i = 1; i <= N; i++) {
            tot+=i;
            
        }
        System.out.println("Total Sum of Numbers : "+tot);
    }
    
}
