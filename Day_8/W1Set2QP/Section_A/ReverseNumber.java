package W1Set2QP.Section_A;

import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enetr a number to reverse:");
        int num=sc.nextInt();
        int rev=0;
        while (num!=0) {
            rev=rev*10 +(num%10);
            num=num/10;
        }
        System.out.println("Reversed Number : "+rev);
    }
    
}
