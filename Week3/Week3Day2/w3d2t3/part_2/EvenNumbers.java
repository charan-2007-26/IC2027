package part_2;

import java.util.Scanner;

public class EvenNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter N value :");
        int N=sc.nextInt();
        for (int i = 1; i <=N; i++) {
            if (i%2==0) {
                System.out.println(i);
            }else{
                continue;
            }
        }
    }

    
}
