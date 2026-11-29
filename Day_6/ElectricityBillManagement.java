package Day_6;

import java.sql.*;
import java.util.Scanner;

public class ElectricityBillManagement {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USER = "root";
    private static final String PASSWORD = "Snehithudu@143";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            while (true) {
                System.out.println("\n=== Electricity Bill Management ===");
                System.out.println("1. Insert electricity bill details");
                System.out.println("2. Display all electricity bills");
                System.out.println("3. Search bill using bill ID");
                System.out.println("4. Display unpaid bills");
                System.out.println("5. Display customers who consumed > 200 units");
                System.out.println("6. Update payment status after payment");
                System.out.println("7. Display total amount of unpaid bills");
                System.out.println("8. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        insertBill(conn, sc);
                        break;
                    case 2:
                        displayAllBills(conn);
                        break;
                    case 3:
                        searchBillById(conn, sc);
                        break;
                    case 4:
                        displayUnpaidBills(conn);
                        break;
                    case 5:
                        displayHighConsumptionCustomers(conn);
                        break;
                    case 6:
                        updatePaymentStatus(conn, sc);
                        break;
                    case 7:
                        displayTotalUnpaidAmount(conn);
                        break;
                    case 8:
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 1. Insert electricity bill details
    private static void insertBill(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Bill ID: ");
        int billId = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Units Consumed: ");
        int units = sc.nextInt();
        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();
        sc.nextLine(); // consume newline
        System.out.print("Enter Payment Status (Paid/Unpaid): ");
        String status = sc.nextLine();

        String sql = "INSERT INTO electricity_bills (bill_id, customer_name, units_consumed, amount, payment_status) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, billId);
            pstmt.setString(2, name);
            pstmt.setInt(3, units);
            pstmt.setDouble(4, amount);
            pstmt.setString(5, status);

            int rows = pstmt.executeUpdate();
            System.out.println(rows + " bill record inserted successfully.");
        }
    }

    // 2. Display all electricity bills
    private static void displayAllBills(Connection conn) throws SQLException {
        String sql = "SELECT * FROM electricity_bills";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            printResultSet(rs);
        }
    }

    // 3. Search bills using bill ID
    private static void searchBillById(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Bill ID to search: ");
        int billId = sc.nextInt();

        String sql = "SELECT * FROM electricity_bills WHERE bill_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, billId);
            try (ResultSet rs = pstmt.executeQuery()) {
                printResultSet(rs);
            }
        }
    }

    // 4. Display unpaid bills
    private static void displayUnpaidBills(Connection conn) throws SQLException {
        String sql = "SELECT * FROM electricity_bills WHERE LOWER(payment_status) = 'unpaid'";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            printResultSet(rs);
        }
    }

    // 5. Display customers who consumed more than 200 units
    private static void displayHighConsumptionCustomers(Connection conn) throws SQLException {
        String sql = "SELECT * FROM electricity_bills WHERE units_consumed > 200";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            printResultSet(rs);
        }
    }

    // 6. Update payment status after payment
    private static void updatePaymentStatus(Connection conn, Scanner sc) throws SQLException {
        System.out.print("Enter Bill ID to mark as Paid: ");
        int billId = sc.nextInt();

        String sql = "UPDATE electricity_bills SET payment_status = 'Paid' WHERE bill_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, billId);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Payment status updated to 'Paid'.");
            } else {
                System.out.println("No bill found with ID: " + billId);
            }
        }
    }

    // 7. Display the total amount of unpaid bills
    private static void displayTotalUnpaidAmount(Connection conn) throws SQLException {
        String sql = "SELECT SUM(amount) AS total_unpaid FROM electricity_bills WHERE LOWER(payment_status) = 'unpaid'";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                double total = rs.getDouble("total_unpaid");
                System.out.printf("Total Amount of Unpaid Bills: %.2f%n", total);
            }
        }
    }

    // Helper method to format and print ResultSet rows
    private static void printResultSet(ResultSet rs) throws SQLException {
        boolean found = false;
        System.out.println("\n---------------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-15s %-12s %-15s%n", "Bill ID", "Customer Name", "Units", "Amount", "Status");
        System.out.println("---------------------------------------------------------------------");
        while (rs.next()) {
            found = true;
            System.out.printf("%-10d %-20s %-15d %-12.2f %-15s%n",
                    rs.getInt("bill_id"),
                    rs.getString("customer_name"),
                    rs.getInt("units_consumed"),
                    rs.getDouble("amount"),
                    rs.getString("payment_status"));
        }
        if (!found) {
            System.out.println("No matching records found.");
        }
        System.out.println("---------------------------------------------------------------------");
    }
}