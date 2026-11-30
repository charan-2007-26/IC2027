package com.smartretail.interfaces;

import com.smartretail.model.CartItem;
import com.smartretail.model.Sale;
import java.sql.SQLException;
import java.util.List;

public interface SalesOperations {
    int checkout(int customerId, String paymentMode, List<CartItem> items) throws SQLException;
    List<Sale> getSales() throws SQLException;
}
