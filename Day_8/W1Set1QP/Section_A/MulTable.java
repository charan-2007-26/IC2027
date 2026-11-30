package W1Set1QP.Section_A;

import java.util.Scanner;

public class MulTable {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to print multiplication Table :");
        int num=sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(num+" x "+i+" = "+num*i);
            
        }
    }
    
}
