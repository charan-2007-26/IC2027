package Day_7.Product_Category_Management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Scanner;

public class ProductCategoryManager {
    private static final String URL = setting("PRODUCT_CATEGORY_DB_URL", "jdbc:mysql://localhost:3306/ecommerce_db");
    private static final String USER = setting("PRODUCT_CATEGORY_DB_USER", "root");
    private static final String PASSWORD = setting("PRODUCT_CATEGORY_DB_PASSWORD", "");

    public static void main(String[] args) {
        try {
            initializeSchema();
            manageCategories();
        } catch (SQLException e) {
            System.err.println("Product category operation failed: " + e.getMessage());
        }
    }

    private static void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS products (" +
                "product_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "product_name VARCHAR(150) NOT NULL, " +
                "category VARCHAR(100) NOT NULL, " +
                "price DECIMAL(12, 2) NOT NULL)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    private static void manageCategories() throws SQLException {
        HashSet<String> categories = new HashSet<>();
        String selectSql = "SELECT category FROM products";
        String insertSql = "INSERT INTO products (product_name, category, price) VALUES (?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement selectStatement = connection.prepareStatement(selectSql);
             ResultSet results = selectStatement.executeQuery();
             Scanner scanner = new Scanner(System.in)) {
            while (results.next()) {
                String category = results.getString("category");
                if (category != null) {
                    category = category.trim();
                    if (!category.isEmpty()) {
                        categories.add(category);
                    }
                }
            }

            printCategories("Unique Categories:", categories);
            String searchCategory = readNonEmptyString(scanner, "\nEnter category to search: ");
            System.out.println("Exists (" + searchCategory + "): " + categories.contains(searchCategory));

            String newCategory = readNonEmptyString(scanner, "\nEnter new category to add: ");
            if (categories.contains(newCategory)) {
                System.out.println("Category already exists: " + newCategory);
            } else {
                String productName = readNonEmptyString(
                        scanner, "Enter sample product name for '" + newCategory + "': ");
                double price = readPrice(scanner);
                insertProduct(connection, insertSql, productName, newCategory, price);
                categories.add(newCategory);
                System.out.println("Added category: " + newCategory);
                System.out.println("Inserted product into MySQL.");
            }

            String removeCategory = readNonEmptyString(scanner, "\nEnter category to remove from HashSet: ");
            boolean removed = categories.remove(removeCategory);
            System.out.println(removed ? "Removed: " + removeCategory : "Not found: " + removeCategory);

            printCategories("\nUpdated Unique Categories:", categories);
            System.out.println("\nTotal unique categories: " + categories.size());
        }
    }

    private static void insertProduct(
            Connection connection,
            String sql,
            String productName,
            String category,
            double price) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, productName);
            statement.setString(2, category);
            statement.setDouble(3, price);
            statement.executeUpdate();
        }
    }

    private static void printCategories(String heading, HashSet<String> categories) {
        System.out.println(heading);
        for (String category : categories) {
            System.out.println("- " + category);
        }
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    private static double readPrice(Scanner scanner) {
        while (true) {
            System.out.print("Enter price: ");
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
