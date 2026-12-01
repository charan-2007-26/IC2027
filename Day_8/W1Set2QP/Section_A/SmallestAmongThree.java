package W1Set2QP.Section_A;

public class SmallestAmongThree {
    public static void main(String[] args) {
        System.out.println("Find the Smallest among three numbers: ");
        int num1=10;
        int num2=20;
        int num3=15;
        if (num1<num2 && num1<num3) {
            System.out.println("Smallest number : "+num1);
            
        }else if(num2<num1 && num2<num3){
            System.out.println("Smallest Number :"+num2);
        }else{
            System.out.println("Smallest Number :"+num3);
        }
    }
    
}
