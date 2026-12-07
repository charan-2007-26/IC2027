import java.util.Scanner;

public class Percentage {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter total marks");
        double marks=sc.nextDouble();
        System.out.println("Enter your marks");
        double myMarks=sc.nextDouble();
        double Percentage=(myMarks/marks)*100;
        System.out.println("percentage : "+Percentage);
    
    }
}
