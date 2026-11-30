package com.smartretail.payment;

public class CardPayment extends Payment {
    private final String cardNumber;
    public CardPayment(String cardNumber) {
        if (cardNumber == null || !cardNumber.matches("\\d{12,19}")) {
            throw new IllegalArgumentException("Enter a card number containing 12 to 19 digits.");
        }
        this.cardNumber = cardNumber;
    }
    @Override public boolean processPayment(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) throw new IllegalArgumentException("Payment amount must be positive.");
        System.out.printf("Card payment of %.2f accepted (card ending %s).%n",
                amount, cardNumber.substring(cardNumber.length() - 4));
        return true;
    }
    @Override public String getPaymentMode() { return "CARD"; }
}
