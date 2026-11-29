package Day_6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class SearchProductsByPriceRange {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USER = "root";
    private static final String PASSWORD = "Snehithudu@143";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter minimum price: ");
        double minPrice = scanner.nextDouble();

        System.out.print("Enter maximum price: ");
        double maxPrice = scanner.nextDouble();

        String query = "SELECT product_name, price FROM product WHERE price BETWEEN ? AND ?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setDouble(1, minPrice);
            pstmt.setDouble(2, maxPrice);

            try (ResultSet rs = pstmt.executeQuery()) {
                boolean found = false;

                System.out.println("\n--- Products in Price Range ---");
                while (rs.next()) {
                    found = true;
                    String name = rs.getString("product_name");
                    double price = rs.getDouble("price");
                    System.out.printf("Product: %-28s | Price: %.2f%n", name, price);
                }

                if (!found) {
                    System.out.println("No products are available in that range.");
                }
            }

        } catch (SQLException e) {
            System.err.println("Database error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
