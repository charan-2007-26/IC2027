package Day_7.Banking_System;

public class BankAccount {
    private int accountId;
    private String customerName;
    private String accountType;
    private double balance;

    public BankAccount(int accountId, String customerName, String accountType, double balance) {
        this.accountId = accountId;
        this.customerName = customerName;
        this.accountType = accountType;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        this.balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient balance.");
        }
        this.balance -= amount;
    }

    public double calculateInterest() {
        return 0.0;
    }

    public void displayAccountInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Account ID    : " + accountId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Account Type  : " + accountType);
        System.out.printf("Balance       : %.2f%n", balance);
        System.out.printf("Interest      : %.2f%n", calculateInterest());
        System.out.println("----------------------------------------");
    }
}
