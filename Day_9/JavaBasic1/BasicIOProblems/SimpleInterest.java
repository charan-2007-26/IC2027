import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Calculate simple interest");
        System.out.println("Enter principal amount:");
        double principle=sc.nextDouble();
        System.out.println("Enter the interest rate in percentage : ");
        double interest=sc.nextDouble();
        System.out.println("Enter time in years : ");
        double time=sc.nextDouble();
        double SimpleInterest=(principle*interest*time)/100;
        System.out.println("Simple interest : "+SimpleInterest);
        double totAmount=SimpleInterest+principle;
        System.out.println("Total amount : "+totAmount );
    }
    
}
