package Day_7.Product_Price_Management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class ProductPriceManager {
    private static final String URL = setting("PRODUCT_PRICE_DB_URL", "jdbc:mysql://localhost:3306/shop_db");
    private static final String USER = setting("PRODUCT_PRICE_DB_USER", "root");
    private static final String PASSWORD = setting("PRODUCT_PRICE_DB_PASSWORD", "");

    public static void main(String[] args) {
        try {
            initializeSchema();
            runManager();
        } catch (SQLException e) {
            System.err.println("Product price operation failed: " + e.getMessage());
        }
    }

    private static void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS products (" +
                "product_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "product_name VARCHAR(150) NOT NULL, " +
                "price DECIMAL(12, 2) NOT NULL, " +
                "stock_quantity INT NOT NULL)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    private static void runManager() throws SQLException {
        List<Product> productList = new ArrayList<>();
        Map<Integer, Double> priceMap = new HashMap<>();
        String selectSql = "SELECT product_id, product_name, price, stock_quantity FROM products ORDER BY product_id";

        try (Connection connection = getConnection();
             Scanner scanner = new Scanner(System.in)) {
            try (PreparedStatement selectStatement = connection.prepareStatement(selectSql);
                 ResultSet results = selectStatement.executeQuery()) {
                loadProducts(results, productList, priceMap);
            }

            System.out.println("--- All Products (ArrayList) ---");
            if (productList.isEmpty()) {
                System.out.println("No products found.");
            } else {
                productList.forEach(System.out::println);
            }

            int searchId = readPositiveInt(scanner, "\nEnter Product ID to search price in HashMap: ");
            if (priceMap.containsKey(searchId)) {
                System.out.println("Price for Product ID " + searchId + ": ₹" + priceMap.get(searchId));
            } else {
                System.out.println("Product ID " + searchId + " not found in HashMap.");
            }

            System.out.println("\n--- Products Costing More Than ₹5,000 ---");
            for (Product product : productList) {
                if (product.getPrice() > 5000.0) {
                    System.out.println(product);
                }
            }

            int updateId = readPositiveInt(scanner, "\nEnter Product ID to update price: ");
            double newPrice = readPrice(scanner);
            if (updatePrice(connection, productList, priceMap, updateId, newPrice)) {
                System.out.println("Updated MySQL, ArrayList, and HashMap successfully.");
            } else {
                System.out.println("No product found with ID " + updateId + " in MySQL.");
            }

            System.out.println("\n--- Final Product List (ArrayList) ---");
            if (productList.isEmpty()) {
                System.out.println("No products found.");
            } else {
                productList.forEach(System.out::println);
            }
        }
    }

    private static void loadProducts(
            ResultSet results,
            List<Product> productList,
            Map<Integer, Double> priceMap) throws SQLException {
        while (results.next()) {
            int id = results.getInt("product_id");
            double price = results.getDouble("price");
            Product product = new Product(
                    id,
                    results.getString("product_name"),
                    price,
                    results.getInt("stock_quantity"));
            productList.add(product);
            priceMap.put(id, price);
        }
    }

    private static boolean updatePrice(
            Connection connection,
            List<Product> productList,
            Map<Integer, Double> priceMap,
            int productId,
            double newPrice) throws SQLException {
        String sql = "UPDATE products SET price = ? WHERE product_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, newPrice);
            statement.setInt(2, productId);
            int rows = statement.executeUpdate();
            if (rows == 0 && !productExists(connection, productId)) {
                productList.removeIf(product -> product.getProductId() == productId);
                priceMap.remove(productId);
                return false;
            }
        }

        boolean foundInList = false;
        for (Product product : productList) {
            if (product.getProductId() == productId) {
                product.setPrice(newPrice);
                foundInList = true;
                break;
            }
        }
        if (!foundInList) {
            productList.clear();
            priceMap.clear();
            String reloadSql = "SELECT product_id, product_name, price, stock_quantity " +
                    "FROM products ORDER BY product_id";
            try (PreparedStatement statement = connection.prepareStatement(reloadSql);
                 ResultSet results = statement.executeQuery()) {
                loadProducts(results, productList, priceMap);
            }
        } else {
            priceMap.put(productId, newPrice);
        }
        return true;
    }

    private static boolean productExists(Connection connection, int productId) throws SQLException {
        String sql = "SELECT 1 FROM products WHERE product_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, productId);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid positive integer.");
                continue;
            }
            System.out.println("Value must be greater than zero.");
        }
    }

    private static double readPrice(Scanner scanner) {
        while (true) {
            System.out.print("Enter new price: ");
            try {
                double price = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(price) && price >= 0) {
                    return price;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid non-negative price.");
                continue;
            }
            System.out.println("Price must be a finite non-negative amount.");
        }
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }
}
