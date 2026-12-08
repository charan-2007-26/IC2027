package part_1;

import java.util.Scanner;

public class PosORNegNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to check it is positive or negative :");
        int num=sc.nextInt();
        if (num>=0) {
            System.out.println("postive number");
            
        }else{
            System.out.println("Negetive");
        }
    }
    
}
