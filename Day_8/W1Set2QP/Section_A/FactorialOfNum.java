package W1Set2QP.Section_A;

import java.util.Scanner;

public class FactorialOfNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to find the factorial of a Number: ");
        int num=sc.nextInt();
        int factorial=1;
        while (num!=0) {
            factorial=factorial*num;
            num=num-1;
        }
        System.out.println("Factorial : "+factorial);
    }
    
}
