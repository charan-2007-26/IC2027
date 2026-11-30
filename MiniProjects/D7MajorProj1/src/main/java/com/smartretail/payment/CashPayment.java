package com.smartretail.payment;

public class CashPayment extends Payment {
    @Override public boolean processPayment(double amount) {
        validateAmount(amount);
        System.out.printf("Cash payment of %.2f accepted.%n", amount);
        return true;
    }
    @Override public String getPaymentMode() { return "CASH"; }
    private void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) throw new IllegalArgumentException("Payment amount must be positive.");
    }
}
