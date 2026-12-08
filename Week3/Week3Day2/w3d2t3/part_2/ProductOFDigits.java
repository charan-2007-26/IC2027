package part_2;

import java.util.Scanner;

public class ProductOFDigits {
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number :");
        int num=sc.nextInt();
        int product=1;
         do{
            product*=num%10;
            num=num/10;  
        }while (num!=0);
        System.out.println(product);
    }
}
