import java.util.Scanner;

public class dayintoyears {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter days : ");
        int userDays=sc.nextInt();
        int years=userDays/365;
        int weeks=(userDays%365)/7;
        int days=(userDays%365)%7;
        System.out.println("years : "+years+ " weeks : "+weeks +" days : "+days);
    }
}
