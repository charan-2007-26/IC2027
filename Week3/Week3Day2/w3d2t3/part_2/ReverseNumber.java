package part_2;

import java.util.Scanner;

public class ReverseNumber {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int num=sc.nextInt();
        int Reverse=0;
         do{
            int digit=num%10;
            Reverse=(Reverse*10)+digit;
            num=num/10;  
        }while (num!=0);
        System.out.println("Reversed Number : "+Reverse);
    
}
}
