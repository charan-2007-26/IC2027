package SetA;

import java.util.Scanner;

public class Cost {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter product price : ");
        double productprice=sc.nextDouble();
        System.out.println("Enter the profit : ");
        double profit=sc.nextDouble();
        double sellingprice=productprice*(profit/100);
        System.out.println("Total selling price : "+sellingprice);

    }
    
}
