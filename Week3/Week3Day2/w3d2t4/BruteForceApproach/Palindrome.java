package BruteForceApproach;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to check Palindrome or Not :");
        int num=sc.nextInt();
        int reverse=0;
        do {
           int digit=num%10;
           reverse=(reverse*10)+digit;
            num=num/100;
        }while (num!=0);
        System.out.println(reverse);
        if (num==reverse) {
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }
}
