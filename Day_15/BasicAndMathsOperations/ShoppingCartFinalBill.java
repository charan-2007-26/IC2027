package BasicAndMathsOperations;

import java.util.Scanner;

public class ShoppingCartFinalBill {
   public static void main(String[] args) {
     Scanner sc=new Scanner(System.in);
     double[] price=new double[5];
     double[] quantity=new double[5];
     double subtotal=0;
     for (int i = 0; i < 5; i++) {
        System.out.println((i+1)+" Enter product price: ");
        price[i]=sc.nextInt();
        System.out.println("Enter product quantity :");
        quantity[i]=sc.nextInt();
        subtotal+=price[i]*quantity[i];
     }
     double finalBill=0;
     double discount=(subtotal*5)/100;
     double gst=(subtotal*18)/100;
     if (subtotal>3000) {
        finalBill=(subtotal+gst)-(discount);
        System.out.println("Final Bill :"+finalBill);
     }else{
        finalBill=subtotal+gst;git
           System.out.println("Final Bill :"+finalBill);
     }

    
   }
    
}
