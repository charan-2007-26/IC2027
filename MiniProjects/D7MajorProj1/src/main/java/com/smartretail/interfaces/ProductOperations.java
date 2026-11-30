package com.smartretail.interfaces;

import com.smartretail.model.Product;
import java.sql.SQLException;
import java.util.List;

public interface ProductOperations {
    int addProduct(Product product) throws SQLException;
    List<Product> getAllProducts() throws SQLException;
    Product getProductById(int productId) throws SQLException;
    List<Product> getProductsByCategory(String category) throws SQLException;
    void updateProduct(Product product) throws SQLException;
    void deleteProduct(int productId) throws SQLException;
    List<Product> getLowStockProducts(int threshold) throws SQLException;
}
