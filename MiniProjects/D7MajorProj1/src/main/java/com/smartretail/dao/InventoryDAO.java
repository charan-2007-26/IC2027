package com.smartretail.dao;

import com.smartretail.interfaces.InventoryOperations;
import com.smartretail.model.StockHistory;
import com.smartretail.util.DBConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class InventoryDAO implements InventoryOperations {
    @Override
    public void addStock(int productId, int quantity) throws SQLException {
        if (quantity <= 0) throw new IllegalArgumentException("Stock quantity must be positive.");
        String updateSql = "UPDATE products SET stock_quantity = stock_quantity + ? WHERE product_id = ?";
        try (Connection connection = DBConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement update = connection.prepareStatement(updateSql)) {
                update.setInt(1, quantity);
                update.setInt(2, productId);
                if (update.executeUpdate() == 0) throw new SQLException("Product " + productId + " was not found.");
                insertHistory(connection, productId, "STOCK_IN", quantity);
                connection.commit();
            } catch (SQLException | RuntimeException exception) {
                rollback(connection, exception);
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    @Override
    public Map<Integer, Integer> getStockLevels() throws SQLException {
        Map<Integer, Integer> stock = new TreeMap<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(
                     "SELECT product_id, stock_quantity FROM products ORDER BY product_id");
             ResultSet result = statement.executeQuery()) {
            while (result.next()) stock.put(result.getInt(1), result.getInt(2));
        }
        return stock;
    }

    @Override
    public List<StockHistory> getStockHistory(int productId) throws SQLException {
        List<StockHistory> history = new ArrayList<>();
        String sql = "SELECT * FROM stock_history WHERE product_id = ? ORDER BY change_date DESC, history_id DESC";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, productId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    history.add(new StockHistory(result.getInt("history_id"), result.getInt("product_id"),
                            result.getString("change_type"), result.getInt("quantity"),
                            result.getDate("change_date")));
                }
            }
        }
        return history;
    }

    static void insertHistory(Connection connection, int productId, String type, int quantity) throws SQLException {
        String sql = "INSERT INTO stock_history (product_id, change_type, quantity, change_date) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, productId);
            statement.setString(2, type);
            statement.setInt(3, quantity);
            statement.setDate(4, new Date(System.currentTimeMillis()));
            statement.executeUpdate();
        }
    }

    private void rollback(Connection connection, Exception original) throws SQLException {
        try {
            connection.rollback();
        } catch (SQLException rollbackFailure) {
            original.addSuppressed(rollbackFailure);
        }
    }
}
