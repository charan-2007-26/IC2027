package com.smartretail.interfaces;

import com.smartretail.model.CartItem;
import com.smartretail.model.Sale;
import com.smartretail.payment.Payment;
import java.sql.SQLException;
import java.util.List;

public interface SalesOperations {
    int checkout(int customerId, Payment payment, List<CartItem> items) throws SQLException;
    List<Sale> getSales() throws SQLException;
}
