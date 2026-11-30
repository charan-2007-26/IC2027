package com.smartretail.dao;

import com.smartretail.interfaces.ProductOperations;
import com.smartretail.model.Product;
import com.smartretail.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO implements ProductOperations {
    @Override
    public int addProduct(Product product) throws SQLException {
        String sql = "INSERT INTO products (product_name, category, price, stock_quantity, supplier) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                statement.setString(1, product.getProductName());
                statement.setString(2, product.getCategory());
                statement.setDouble(3, product.getPrice());
                statement.setInt(4, product.getStockQuantity());
                statement.setString(5, product.getSupplier());
                statement.executeUpdate();
                int productId;
                try (ResultSet keys = statement.getGeneratedKeys()) {
                    if (!keys.next()) throw new SQLException("Creating product did not return an ID.");
                    productId = keys.getInt(1);
                }
                if (product.getStockQuantity() > 0) {
                    InventoryDAO.insertHistory(connection, productId, "STOCK_IN", product.getStockQuantity());
                }
                connection.commit();
                return productId;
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
    public List<Product> getAllProducts() throws SQLException {
        return queryProducts("SELECT * FROM products ORDER BY product_id", null);
    }

    @Override
    public Product getProductById(int productId) throws SQLException {
        List<Product> products = queryProducts("SELECT * FROM products WHERE product_id = ?", productId);
        return products.isEmpty() ? null : products.get(0);
    }

    @Override
    public List<Product> getProductsByCategory(String category) throws SQLException {
        String sql = "SELECT * FROM products WHERE LOWER(category) = LOWER(?) ORDER BY product_name";
        return queryProducts(sql, category);
    }

    @Override
    public void updateProduct(Product product) throws SQLException {
        String sql = "UPDATE products SET product_name = ?, category = ?, price = ?, stock_quantity = ?, supplier = ? WHERE product_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, product.getProductName());
            statement.setString(2, product.getCategory());
            statement.setDouble(3, product.getPrice());
            statement.setInt(4, product.getStockQuantity());
            statement.setString(5, product.getSupplier());
            statement.setInt(6, product.getProductId());
            if (statement.executeUpdate() == 0) throw new SQLException("Product " + product.getProductId() + " was not found.");
        }
    }

    @Override
    public void deleteProduct(int productId) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM products WHERE product_id = ?")) {
            statement.setInt(1, productId);
            if (statement.executeUpdate() == 0) throw new SQLException("Product " + productId + " was not found.");
        }
    }

    @Override
    public List<Product> getLowStockProducts(int threshold) throws SQLException {
        String sql = "SELECT * FROM products WHERE stock_quantity < ? ORDER BY stock_quantity, product_name";
        return queryProducts(sql, threshold);
    }

    private List<Product> queryProducts(String sql, Object parameter) throws SQLException {
        List<Product> products = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            if (parameter != null) statement.setObject(1, parameter);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    products.add(new Product(result.getInt("product_id"), result.getString("product_name"),
                            result.getString("category"), result.getDouble("price"),
                            result.getInt("stock_quantity"), result.getString("supplier")));
                }
            }
        }
        return products;
    }
}
