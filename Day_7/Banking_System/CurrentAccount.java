package Day_7.Banking_System;

public class CurrentAccount extends BankAccount {
    private static final double INTEREST_RATE = 0.01; // 1% nominal interest

    public CurrentAccount(int accountId, String customerName, double balance) {
        super(accountId, customerName, "Current", balance);
    }

    @Override
    public double calculateInterest() {
        return getBalance() * INTEREST_RATE;
    }
}