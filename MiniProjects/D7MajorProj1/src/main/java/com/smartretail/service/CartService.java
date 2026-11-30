package com.smartretail.service;

import com.smartretail.model.Product;
import com.smartretail.model.ShoppingCart;
import java.sql.SQLException;
import java.util.LinkedHashSet;
import java.util.Set;

public class CartService {
    private final ProductService products;
    private final ShoppingCart cart = new ShoppingCart();
    private final Set<Integer> recentlyViewedProductIds = new LinkedHashSet<>();

    public CartService(ProductService products) { this.products = products; }

    public void addProduct(int productId, int quantity) throws SQLException {
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be positive.");
        Product product = products.getProductById(productId);
        if (product == null) throw new IllegalArgumentException("Product " + productId + " was not found.");
        if (product.getStockQuantity() < quantity) throw new IllegalArgumentException("Insufficient stock.");
        cart.add(product, quantity);
        recentlyViewedProductIds.add(productId);
    }

    public boolean removeProduct(int productId) { return cart.remove(productId); }
    public ShoppingCart getCart() { return cart; }
    public Set<Integer> getRecentlyViewedProductIds() { return new LinkedHashSet<>(recentlyViewedProductIds); }
}
