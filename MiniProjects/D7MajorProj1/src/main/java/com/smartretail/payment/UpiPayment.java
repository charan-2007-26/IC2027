package com.smartretail.payment;

public class UpiPayment extends Payment {
    private final String upiId;
    public UpiPayment(String upiId) {
        if (upiId == null || upiId.trim().isEmpty()) throw new IllegalArgumentException("UPI ID is required.");
        this.upiId = upiId.trim();
    }
    @Override public boolean processPayment(double amount) {
        validateAmount(amount);
        System.out.printf("UPI payment of %.2f accepted for %s.%n", amount, upiId);
        return true;
    }
    @Override public String getPaymentMode() { return "UPI"; }
    private void validateAmount(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) throw new IllegalArgumentException("Payment amount must be positive.");
    }
}
