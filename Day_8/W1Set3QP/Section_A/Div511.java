package Day_8.W1Set3QP.Section_A;

import java.util.Scanner;

public class Div511 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number to check is divisible with 5 and 11");
        int num=sc.nextInt();
        if (num%5==0 && num%11==0) {
            System.out.println("Divisible");
        }else{
            System.out.println("Not Divisible");
        }
    }
}
