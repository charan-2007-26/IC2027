package Week3_tasks;

import java.util.Scanner;

class BankAccount{
    int account_number;
    String account_holder;
    double balance;
    public BankAccount(int account_number, String account_holder, double balance) {
        this.account_number = account_number;
        this.account_holder = account_holder;
        this.balance = balance;
    }
    void deposit(double amount){
        balance+=amount;
        System.out.println(balance);

    }
    void withdraw(double amount){
        if (balance > amount) {
            balance-=amount;
            System.out.println("Withdraw successfully");
        }else{
            System.out.println("Insufficient balance");
        }

    }
    void displayBalance(){
        System.out.println("available balance : "+balance);

    }

}

public class w3t2 {
    public static void main(String[] args) {
        
        BankAccount ba=new BankAccount(1234, "charan", 1000);
        ba.deposit(500);
        ba.displayBalance();
        ba.withdraw(400);
        ba.displayBalance();
        
    }
    
}
