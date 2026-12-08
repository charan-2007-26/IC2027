package part_2;

import java.util.Scanner;

public class LargestDigitOFNum {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int num=sc.nextInt();
        int Largest=0;
         do{
            int digit=num%10;
            if (Largest<digit) {
                Largest=digit;
            }
            num=num/10;  
        }while (num!=0);
        System.out.println("Largest Digit : "+Largest);
}
}