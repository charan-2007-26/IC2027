package W1Set1QP.Section_A;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number to Calculate sum of digits of a given number");
        int num=sc.nextInt();
        int temp=num;
        int sum=0;
        int digit=0;
        while (num!=0) {
            digit=num%10;
            sum+=digit;
            num=num/10;
        }

        System.out.println("sum of digits of a "+temp+" number: "+sum);
    }
    
}
