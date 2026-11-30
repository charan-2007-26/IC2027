package com.smartretail.interfaces;

import com.smartretail.model.StockHistory;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface InventoryOperations {
    void addStock(int productId, int quantity) throws SQLException;
    Map<Integer, Integer> getStockLevels() throws SQLException;
    List<StockHistory> getStockHistory(int productId) throws SQLException;
}
