package com.smartretail.dao;

import com.smartretail.interfaces.SalesOperations;
import com.smartretail.model.CartItem;
import com.smartretail.model.Sale;
import com.smartretail.payment.Payment;
import com.smartretail.util.DBConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SalesDAO implements SalesOperations {
    @Override
    public int checkout(int customerId, Payment payment, List<CartItem> items) throws SQLException {
        if (items == null || items.isEmpty()) throw new IllegalArgumentException("Cannot check out an empty cart.");
        if (payment == null) throw new IllegalArgumentException("A payment method is required.");
        String paymentMode = payment.getPaymentMode();
        if (!"CASH".equals(paymentMode) && !"UPI".equals(paymentMode) && !"CARD".equals(paymentMode)) {
            throw new IllegalArgumentException("Unsupported payment mode.");
        }

        try (Connection connection = DBConnection.getConnection()) {
            connection.setAutoCommit(false);
            try {
                double total = 0;
                for (CartItem item : items) {
                    if (item.getQuantity() <= 0) throw new IllegalArgumentException("Item quantities must be positive.");
                    String lockSql = "SELECT stock_quantity, price FROM products WHERE product_id = ? FOR UPDATE";
                    try (PreparedStatement lock = connection.prepareStatement(lockSql)) {
                        lock.setInt(1, item.getProduct().getProductId());
                        try (ResultSet result = lock.executeQuery()) {
                            if (!result.next()) throw new SQLException("Product " + item.getProduct().getProductId() + " was not found.");
                            int available = result.getInt("stock_quantity");
                            if (available < item.getQuantity()) {
                                throw new SQLException("Insufficient stock for product " + item.getProduct().getProductId()
                                        + ": " + available + " available.");
                            }
                            item.getProduct().setPrice(result.getDouble("price"));
                            total += item.getProduct().getPrice() * item.getQuantity();
                        }
                    }
                }

                if (!payment.processPayment(total)) throw new SQLException("Payment was declined.");
                int saleId = insertSale(connection, customerId, paymentMode, total);
                for (CartItem item : items) {
                    insertSaleItem(connection, saleId, item);
                    reduceStock(connection, item.getProduct().getProductId(), item.getQuantity());
                    InventoryDAO.insertHistory(connection, item.getProduct().getProductId(), "SALE", item.getQuantity());
                }
                connection.commit();
                return saleId;
            } catch (SQLException | RuntimeException exception) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackFailure) {
                    exception.addSuppressed(rollbackFailure);
                }
                throw exception;
            } finally {
                connection.setAutoCommit(true);
            }
        }
    }

    @Override
    public List<Sale> getSales() throws SQLException {
        List<Sale> sales = new ArrayList<>();
        String sql = "SELECT * FROM sales ORDER BY sale_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                sales.add(new Sale(result.getInt("sale_id"), result.getInt("customer_id"),
                        result.getDate("sale_date"), result.getDouble("total_amount"),
                        result.getString("payment_mode")));
            }
        }
        return sales;
    }

    public double getTotalRevenue() throws SQLException {
        return getSingleDouble("SELECT COALESCE(SUM(total_amount), 0) FROM sales");
    }

    public double getAverageSale() throws SQLException {
        return getSingleDouble("SELECT COALESCE(AVG(total_amount), 0) FROM sales");
    }

    public Map<String, Integer> getBestSellers() throws SQLException {
        Map<String, Integer> bestSellers = new LinkedHashMap<>();
        String sql = "SELECT p.product_name, SUM(si.quantity) AS units_sold "
                + "FROM sale_items si JOIN products p ON p.product_id = si.product_id "
                + "GROUP BY p.product_id, p.product_name ORDER BY units_sold DESC, p.product_name";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) bestSellers.put(result.getString("product_name"), result.getInt("units_sold"));
        }
        return bestSellers;
    }

    public Map<String, Double> getPaymentBreakdown() throws SQLException {
        Map<String, Double> breakdown = new LinkedHashMap<>();
        String sql = "SELECT payment_mode, SUM(total_amount) AS revenue FROM sales GROUP BY payment_mode ORDER BY payment_mode";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) breakdown.put(result.getString("payment_mode"), result.getDouble("revenue"));
        }
        return breakdown;
    }

    private int insertSale(Connection connection, int customerId, String mode, double total) throws SQLException {
        String sql = "INSERT INTO sales (customer_id, sale_date, total_amount, payment_mode) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, customerId);
            statement.setDate(2, new Date(System.currentTimeMillis()));
            statement.setDouble(3, total);
            statement.setString(4, mode);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("Creating sale did not return an ID.");
                return keys.getInt(1);
            }
        }
    }

    private void insertSaleItem(Connection connection, int saleId, CartItem item) throws SQLException {
        double price = item.getProduct().getPrice();
        String sql = "INSERT INTO sale_items (sale_id, product_id, quantity, price, subtotal) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, saleId);
            statement.setInt(2, item.getProduct().getProductId());
            statement.setInt(3, item.getQuantity());
            statement.setDouble(4, price);
            statement.setDouble(5, price * item.getQuantity());
            statement.executeUpdate();
        }
    }

    private void reduceStock(Connection connection, int productId, int quantity) throws SQLException {
        String sql = "UPDATE products SET stock_quantity = stock_quantity - ? WHERE product_id = ? AND stock_quantity >= ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, quantity);
            statement.setInt(2, productId);
            statement.setInt(3, quantity);
            if (statement.executeUpdate() != 1) throw new SQLException("Stock changed during checkout for product " + productId + ".");
        }
    }

    private double getSingleDouble(String sql) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            if (!result.next()) throw new SQLException("Report query returned no result.");
            return result.getDouble(1);
        }
    }
}
