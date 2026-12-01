package Day_9.JavaBasics2.BasicIOProgrammin;

public class Calculate_bill {
    public static void main(String[] args) {
        //Write a Java program to calculate the total bill amount after applying a given discount percentage.
        double amount=1000.00;
        double discount=0.10;
        double total=amount-(amount*discount);
        System.out.println("Total Amount after applying discount : "+total);

    }
    
}
