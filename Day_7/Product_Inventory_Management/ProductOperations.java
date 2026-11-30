package Day_7.Product_Inventory_Management;

import java.util.List;

public interface ProductOperations {
    void addProduct(Product product);
    List<Product> viewProducts();
    Product searchProduct(int productId);
    void updateProduct(Product product);
    void deleteProduct(int productId);
    List<Product> getLowStockProducts(int threshold);
}
