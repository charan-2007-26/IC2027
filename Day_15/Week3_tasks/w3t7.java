package Week3_tasks;
class ATM{
   private int account_no;
   private int pin;
   private double balance;

   
   public ATM(int account_no, int pin, double balance) {
    this.account_no = account_no;
    this.pin = pin;
    this.balance = balance;
}
   public int getAccount_no() {
    return account_no;
   }
   public void setAccount_no(int account_no) {
    this.account_no = account_no;
   }
   public int getPin() {
    return pin;
   }
   public void setPin(int pin) {
    this.pin = pin;
   }
   public double getBalance() {
    return balance;
   }
   public void setBalance(double balance) {
    this.balance = balance;
   }
   

   void balanceEnquiry(int pin){
       if (getPin()==pin) {
        System.out.println(getBalance());
       }else{
        System.out.println("Invalid Pin");
       }
    
   }
    void withdrawal(int pin,double amount){
        if (getPin()==pin) {
          setBalance(getBalance()-amount);
          System.out.println("Avalable Balance : "+getBalance());
        
        }else{
            System.out.println("Invalid PIN");
        }
    }
}

public class w3t7 {
    public static void main(String[] args) {
        ATM atm=new ATM(123, 143, 2000);
        atm.balanceEnquiry(143);
        atm.withdrawal(143, 100);
    }
    
}
