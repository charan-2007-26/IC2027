import java.util.Scanner;

public class calculateTotalAmountAfterDiscount {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter product actual price :");
        double productPrice=sc.nextDouble();
        System.out.println("Enter discount  : ");
        double discount=sc.nextDouble();
        double totPrice=productPrice-(productPrice*discount)/100;
        System.out.println("total price after applying discount :"+totPrice);
    }
    
}
