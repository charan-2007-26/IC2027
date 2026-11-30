package W1Set1QP.Section_A;

import java.util.Scanner;

public class EvenORodd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number to check even or odd :");
        int num=sc.nextInt();
       String res=(num%2==0) ? "Even" : "Odd";
       System.out.println(res);
    }
}
