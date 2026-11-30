package com.smartretail.service;

import com.smartretail.dao.InventoryDAO;
import com.smartretail.interfaces.InventoryOperations;
import com.smartretail.model.StockHistory;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class InventoryService implements InventoryOperations {
    private final InventoryOperations inventoryDAO;
    private final Map<Integer, Integer> stockByProduct = new TreeMap<>();

    public InventoryService() { this(new InventoryDAO()); }
    public InventoryService(InventoryOperations inventoryDAO) { this.inventoryDAO = inventoryDAO; }

    @Override
    public void addStock(int productId, int quantity) throws SQLException {
        if (quantity <= 0) throw new IllegalArgumentException("Stock quantity must be positive.");
        inventoryDAO.addStock(productId, quantity);
        stockByProduct.clear();
    }

    @Override
    public Map<Integer, Integer> getStockLevels() throws SQLException {
        stockByProduct.clear();
        stockByProduct.putAll(inventoryDAO.getStockLevels());
        return new TreeMap<>(stockByProduct);
    }

    @Override
    public List<StockHistory> getStockHistory(int productId) throws SQLException {
        return inventoryDAO.getStockHistory(productId);
    }
}
