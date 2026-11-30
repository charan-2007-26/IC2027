package W1Set1QP.Section_A;

public class LargestAmongThree {
    public static void main(String[] args) {
     int num1=10;
     int num2=20;
     int num3=15;
     if (num1>num2 && num1>num3) {
        System.out.println("Largest Among three numbers : "+num1);
     } 
     else if (num2>num3 && num2 > num1) {
          System.out.println("Largest Among three numbers : "+num2);         
     } 
     else{
        System.out.println("Largest Among three numbers : "+num3);         
     }
    }
    
}
