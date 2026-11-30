package com.smartretail.model;

import java.util.LinkedList;
import java.util.List;

public class ShoppingCart {
    private final List<CartItem> items = new LinkedList<>();

    public List<CartItem> getItems() { return new LinkedList<>(items); }

    public void add(Product product, int quantity) {
        for (CartItem item : items) {
            if (item.getProduct().getProductId() == product.getProductId()) {
                int updatedQuantity = item.getQuantity() + quantity;
                if (updatedQuantity > product.getStockQuantity()) {
                    throw new IllegalArgumentException("Requested quantity exceeds available stock.");
                }
                item.setQuantity(updatedQuantity);
                return;
            }
        }
        items.add(new CartItem(product, quantity));
    }

    public boolean remove(int productId) {
        return items.removeIf(item -> item.getProduct().getProductId() == productId);
    }

    public double getTotal() {
        double total = 0;
        for (CartItem item : items) total += item.getSubtotal();
        return total;
    }

    public boolean isEmpty() { return items.isEmpty(); }
    public void clear() { items.clear(); }
}
