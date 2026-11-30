package com.smartretail.service;

import com.smartretail.dao.SalesDAO;
import com.smartretail.interfaces.SalesOperations;
import com.smartretail.model.ShoppingCart;
import com.smartretail.payment.Payment;
import java.sql.SQLException;

public class BillingService {
    private final SalesOperations sales;

    public BillingService() { this(new SalesDAO()); }
    public BillingService(SalesOperations sales) { this.sales = sales; }

    public int checkout(int customerId, ShoppingCart cart, Payment payment) throws SQLException {
        if (cart == null || cart.isEmpty()) throw new IllegalArgumentException("The cart is empty.");
        if (payment == null) throw new IllegalArgumentException("A payment method is required.");
        double total = cart.getTotal();
        if (!payment.processPayment(total)) throw new IllegalStateException("Payment was declined.");
        int saleId = sales.checkout(customerId, payment.getPaymentMode(), cart.getItems());
        cart.clear();
        return saleId;
    }
}
