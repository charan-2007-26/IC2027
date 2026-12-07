import java.util.Scanner;

public class TotalSalary {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter basic salary:");
        double baseSalary=sc.nextDouble();
        System.out.println("Enter HRA : ");
        double HRA=sc.nextDouble();
        System.out.println("Enter DA :");
        double DA=sc.nextDouble();

        Double totalSalary=baseSalary+((baseSalary*HRA)/100)+((baseSalary*DA)/100);
        System.out.println("Total Salary : "+totalSalary);
    }
    
}
