package W1Set1QP.Section_A;

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter number to check Palindrome or not :");
         int num=sc.nextInt();
         int temp=num;
         int digit=0;
         int rev=0;
         while (num!=0){
            digit =num%10;
            rev=rev * 10 + digit;
            num=num/10;  
         }
         String Palindrome=(rev==temp) ? "Palindrome" : "Not Palindrome";
         System.out.println(Palindrome);
    }
}
