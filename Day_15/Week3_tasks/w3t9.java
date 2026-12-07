package Week3_tasks;

import java.util.Scanner;

class MobileRecharge{
    Scanner sc=new Scanner(System.in);
    long mobile_number;
    String operator;
    private double recharge_amount;
    int validity;
    public MobileRecharge(long mobile_number, String operator, double recharge_amount, int validity) {
        this.mobile_number = mobile_number;
        this.operator = operator;
        this.recharge_amount = recharge_amount;
        this.validity = validity;
    }
    
    public double getRecharge_amount() {
        return recharge_amount;
    }

    public void setRecharge_amount(double recharge_amount) {
        this.recharge_amount = recharge_amount;
    }

    void Recharge(){
        if (mobile_number>600000000 && recharge_amount >=349 ) {
            System.out.println("conform you recharge : y/n");
            char ch=sc.next().charAt(0);
            if(ch=='y'){
                System.err.println("Recharge Successfully");
            }else{
                System.out.println("Recharge failed!!!");
            }


        }else{
            System.out.println("Invalid Plan");
        }
    }

}

public class w3t9 {
    public static void main(String[] args) {
        MobileRecharge recharge=new MobileRecharge(73097545, "airtel", 349, 28);
        recharge.Recharge();
    }
    
}
