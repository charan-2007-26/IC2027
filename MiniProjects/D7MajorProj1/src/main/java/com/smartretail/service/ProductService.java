package com.smartretail.service;

import com.smartretail.dao.ProductDAO;
import com.smartretail.interfaces.ProductOperations;
import com.smartretail.model.Product;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class ProductService implements ProductOperations {
    private final ProductOperations productDAO;
    private final Map<Integer, Product> productsById = new HashMap<>();
    private final Set<String> categories = new HashSet<>();
    private final TreeSet<Double> prices = new TreeSet<>();

    public ProductService() { this(new ProductDAO()); }
    public ProductService(ProductOperations productDAO) { this.productDAO = productDAO; }

    @Override
    public int addProduct(Product product) throws SQLException {
        validate(product);
        int id = productDAO.addProduct(product);
        product.setProductId(id);
        productsById.put(id, product);
        refreshCatalogSets();
        return id;
    }

    @Override
    public List<Product> getAllProducts() throws SQLException {
        List<Product> products = new ArrayList<>(productDAO.getAllProducts());
        productsById.clear();
        for (Product product : products) productsById.put(product.getProductId(), product);
        refreshCatalogSets(products);
        return products;
    }

    @Override
    public Product getProductById(int productId) throws SQLException {
        Product cached = productsById.get(productId);
        if (cached != null) return cached;
        Product product = productDAO.getProductById(productId);
        if (product != null) {
            productsById.put(productId, product);
            categories.add(product.getCategory());
            prices.add(product.getPrice());
        }
        return product;
    }

    @Override
    public List<Product> getProductsByCategory(String category) throws SQLException {
        return new ArrayList<>(productDAO.getProductsByCategory(category));
    }

    @Override
    public void updateProduct(Product product) throws SQLException {
        validate(product);
        productDAO.updateProduct(product);
        productsById.put(product.getProductId(), product);
        refreshCatalogSets();
    }

    @Override
    public void deleteProduct(int productId) throws SQLException {
        productDAO.deleteProduct(productId);
        productsById.remove(productId);
        refreshCatalogSets();
    }

    @Override
    public List<Product> getLowStockProducts(int threshold) throws SQLException {
        if (threshold < 0) throw new IllegalArgumentException("Stock threshold cannot be negative.");
        return new ArrayList<>(productDAO.getLowStockProducts(threshold));
    }

    private void refreshCatalogSets() {
        refreshCatalogSets(new ArrayList<>(productsById.values()));
    }

    private void refreshCatalogSets(List<Product> products) {
        categories.clear();
        prices.clear();
        for (Product product : products) {
            categories.add(product.getCategory());
            prices.add(product.getPrice());
        }
    }

    private void validate(Product product) {
        if (product == null || blank(product.getProductName()) || blank(product.getCategory())
                || blank(product.getSupplier()) || !Double.isFinite(product.getPrice()) || product.getPrice() <= 0
                || product.getStockQuantity() < 0) {
            throw new IllegalArgumentException("Product requires a name, category, supplier, positive price, and non-negative stock.");
        }
    }

    private boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
