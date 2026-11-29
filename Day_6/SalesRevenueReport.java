package Day_6;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SalesRevenueReport {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Snehithudu@143";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            System.out.println("Connected to database successfully!\n");

            // 1. Create sales table
            createSalesTable(conn);

            // 2. Insert at least 15 sales records
            insertSampleSales(conn);

            // 3. Display all sales
            displayAllSales(conn);

            // 4, 5, 6, 7, 8. Calculate aggregate metrics
            generateSummaryReport(conn);

            // 9. Display sales records for a particular date
            displaySalesByDate(conn, Date.valueOf("2026-11-25"));

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Requirement 1: Create a sales table
    private static void createSalesTable(Connection conn) throws SQLException {
        String dropSql = "DROP TABLE IF EXISTS sales";
        String createSql = """
            CREATE TABLE sales (
                sale_id INT AUTO_INCREMENT PRIMARY KEY,
                product_name VARCHAR(100) NOT NULL,
                amount DECIMAL(10, 2) NOT NULL,
                sale_date DATE NOT NULL
            )
            """;

        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(dropSql);
            stmt.executeUpdate(createSql);
            System.out.println("1. Sales table created.");
        }
    }

    // Requirement 2: Insert at least 15 sales records
    private static void insertSampleSales(Connection conn) throws SQLException {
        String insertSql = "INSERT INTO sales (product_name, amount, sale_date) VALUES (?, ?, ?)";

        Object[][] records = {
            {"Laptop", 1200.00, "2026-11-25"},
            {"Wireless Mouse", 25.50, "2026-11-25"},
            {"Mechanical Keyboard", 85.00, "2026-11-25"},
            {"27-inch Monitor", 310.00, "2026-11-26"},
            {"USB-C Hub", 45.00, "2026-11-26"},
            {"Webcam", 60.00, "2026-11-26"},
            {"External SSD 1TB", 110.00, "2026-11-27"},
            {"Noise Cancelling Headphones", 250.00, "2026-11-27"},
            {"Desk Lamp", 35.00, "2026-11-27"},
            {"Ergonomic Chair", 450.00, "2026-11-28"},
            {"Standing Desk", 600.00, "2026-11-28"},
            {"Microphone", 130.00, "2026-11-28"},
            {"Smartphone", 899.99, "2026-11-29"},
            {"Tablet", 499.99, "2026-11-29"},
            {"Smartwatch", 199.99, "2026-11-29"}
        };

        try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
            for (Object[] row : records) {
                pstmt.setString(1, (String) row[0]);
                pstmt.setDouble(2, (Double) row[1]);
                pstmt.setDate(3, Date.valueOf((String) row[2]));
                pstmt.addBatch();
            }
            int[] inserted = pstmt.executeBatch();
            System.out.println("2. Inserted " + inserted.length + " sales records.\n");
        }
    }

    // Requirement 3: Display all sales
    private static void displayAllSales(Connection conn) throws SQLException {
        String selectSql = "SELECT sale_id, product_name, amount, sale_date FROM sales";

        System.out.println("--- 3. All Sales Records ---");
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(selectSql)) {

            while (rs.next()) {
                System.out.printf("ID: %d | Product: %-27s | Amount: $%7.2f | Date: %s%n",
                        rs.getInt("sale_id"),
                        rs.getString("product_name"),
                        rs.getDouble("amount"),
                        rs.getDate("sale_date"));
            }
            System.out.println();
        }
    }

    // Requirements 4, 5, 6, 7, 8: Aggregate Functions
    private static void generateSummaryReport(Connection conn) throws SQLException {
        String aggregateSql = """
            SELECT 
                SUM(amount) AS total_revenue,
                AVG(amount) AS average_sale,
                MAX(amount) AS highest_sale,
                MIN(amount) AS lowest_sale,
                COUNT(*) AS total_transactions
            FROM sales
            """;

        System.out.println("--- 4-8. Sales Summary Report ---");
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(aggregateSql)) {

            if (rs.next()) {
                System.out.printf("4. Total Revenue:       $%.2f%n", rs.getDouble("total_revenue"));
                System.out.printf("5. Average Sale Amount: $%.2f%n", rs.getDouble("average_sale"));
                System.out.printf("6. Highest Sale Amount: $%.2f%n", rs.getDouble("highest_sale"));
                System.out.printf("7. Lowest Sale Amount:  $%.2f%n", rs.getDouble("lowest_sale"));
                System.out.printf("8. Total Transactions:  %d%n%n", rs.getInt("total_transactions"));
            }
        }
    }

    // Requirement 9: Display sales records for a particular date
    private static void displaySalesByDate(Connection conn, Date targetDate) throws SQLException {
        String dateSql = "SELECT sale_id, product_name, amount, sale_date FROM sales WHERE sale_date = ?";

        System.out.println("--- 9. Sales Records for " + targetDate + " ---");
        try (PreparedStatement pstmt = conn.prepareStatement(dateSql)) {
            pstmt.setDate(1, targetDate);

            try (ResultSet rs = pstmt.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.printf("ID: %d | Product: %-27s | Amount: $%7.2f | Date: %s%n",
                            rs.getInt("sale_id"),
                            rs.getString("product_name"),
                            rs.getDouble("amount"),
                            rs.getDate("sale_date"));
                }
                if (!found) {
                    System.out.println("No sales found for this date.");
                }
            }
        }
    }
}