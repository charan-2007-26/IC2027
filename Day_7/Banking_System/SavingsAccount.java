package Day_7.Banking_System;

public class SavingsAccount extends BankAccount {
    private static final double INTEREST_RATE = 0.04; // 4% annual interest

    public SavingsAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, "Savings", balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }
}
