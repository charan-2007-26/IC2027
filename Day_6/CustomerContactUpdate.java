package Day_6;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class CustomerContactUpdate {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Snehithudu@143";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

            setupTableAndRecords(conn);

            System.out.print("Enter Customer ID to search: ");
            int customerId = scanner.nextInt();
            scanner.nextLine();

            if (displayCustomerContact(conn, customerId)) {
                System.out.print("Enter new email: ");
                String newEmail = scanner.nextLine();

                System.out.print("Enter new phone number: ");
                String newPhone = scanner.nextLine();

                updateCustomerContact(conn, customerId, newEmail, newPhone);

                System.out.println("\n--- Updated Customer Details ---");
                displayFullCustomerDetails(conn, customerId);
            } else {
                System.out.println("Customer with ID " + customerId + " not found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void setupTableAndRecords(Connection conn) throws SQLException {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS customer (" +
                "customer_id INT PRIMARY KEY, " +
                "name VARCHAR(100) NOT NULL, " +
                "email VARCHAR(100) NOT NULL, " +
                "phone VARCHAR(20) NOT NULL)";

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(createTableSQL);
        }

        String checkCountSQL = "SELECT COUNT(*) FROM customer";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(checkCountSQL)) {
            if (rs.next() && rs.getInt(1) == 0) {
                String insertSQL = "INSERT INTO customer (customer_id, name, email, phone) VALUES (?, ?, ?, ?)";
                try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
                    Object[][] customers = {
                            {101, "Aarav Sharma", "aarav.sharma@example.com", "9876543210"},
                            {102, "Priya Patel", "priya.patel@example.com", "9876543211"},
                            {103, "Rohan Verma", "rohan.verma@example.com", "9876543212"},
                            {104, "Ananya Reddy", "ananya.reddy@example.com", "9876543213"},
                            {105, "Vikram Nair", "vikram.nair@example.com", "9876543214"},
                            {106, "Sneha Iyer", "sneha.iyer@example.com", "9876543215"},
                            {107, "Karthik Rao", "karthik.rao@example.com", "9876543216"},
                            {108, "Meera Joshi", "meera.joshi@example.com", "9876543217"},
                            {109, "Arjun Das", "arjun.das@example.com", "9876543218"},
                            {110, "Divya Menon", "divya.menon@example.com", "9876543219"}
                    };

                    for (Object[] c : customers) {
                        pstmt.setInt(1, (int) c[0]);
                        pstmt.setString(2, (String) c[1]);
                        pstmt.setString(3, (String) c[2]);
                        pstmt.setString(4, (String) c[3]);
                        pstmt.addBatch();
                    }
                    pstmt.executeBatch();
                }
            }
        }
    }

    private static boolean displayCustomerContact(Connection conn, int customerId) throws SQLException {
        String selectSQL = "SELECT email, phone FROM customer WHERE customer_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(selectSQL)) {
            pstmt.setInt(1, customerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Existing Email: " + rs.getString("email"));
                    System.out.println("Existing Phone: " + rs.getString("phone"));
                    return true;
                }
            }
        }
        return false;
    }

    private static void updateCustomerContact(Connection conn, int customerId, String email, String phone) throws SQLException {
        String updateSQL = "UPDATE customer SET email = ?, phone = ? WHERE customer_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(updateSQL)) {
            pstmt.setString(1, email);
            pstmt.setString(2, phone);
            pstmt.setInt(3, customerId);
            pstmt.executeUpdate();
        }
    }

    private static void displayFullCustomerDetails(Connection conn, int customerId) throws SQLException {
        String selectSQL = "SELECT customer_id, name, email, phone FROM customer WHERE customer_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(selectSQL)) {
            pstmt.setInt(1, customerId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Customer ID: " + rs.getInt("customer_id"));
                    System.out.println("Name: " + rs.getString("name"));
                    System.out.println("Updated Email: " + rs.getString("email"));
                    System.out.println("Updated Phone: " + rs.getString("phone"));
                }
            }
        }
    }
}