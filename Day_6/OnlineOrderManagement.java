package Day_6;

import java.sql.*;
import java.util.Scanner;

public class OnlineOrderManagement {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USER = "root";
    private static final String PASSWORD = "Snehithudu@143";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void insertOrder(Scanner sc) {
        String sql = "INSERT INTO orders (order_id, customer_name, product_name, quantity, total_amount, order_status) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            System.out.print("Enter Order ID: ");
            int orderId = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine().trim();

            System.out.print("Enter Product Name: ");
            String productName = sc.nextLine().trim();

            System.out.print("Enter Quantity: ");
            int quantity = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter Total Amount: ");
            double totalAmount = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Enter Order Status: ");
            String orderStatus = sc.nextLine().trim();

            pstmt.setInt(1, orderId);
            pstmt.setString(2, customerName);
            pstmt.setString(3, productName);
            pstmt.setInt(4, quantity);
            pstmt.setDouble(5, totalAmount);
            pstmt.setString(6, orderStatus);

            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? "Order inserted successfully." : "Failed to insert order.");
        } catch (SQLException | NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printOrders(ResultSet rs) throws SQLException {
        boolean found = false;
        System.out.println("\n-----------------------------------------------------------------------------------------------");
        System.out.printf("%-10s %-20s %-20s %-10s %-14s %-15s%n",
                "Order ID", "Customer Name", "Product Name", "Quantity", "Total Amount", "Order Status");
        System.out.println("-----------------------------------------------------------------------------------------------");
        while (rs.next()) {
            found = true;
            System.out.printf("%-10d %-20s %-20s %-10d %-14.2f %-15s%n",
                    rs.getInt("order_id"),
                    rs.getString("customer_name"),
                    rs.getString("product_name"),
                    rs.getInt("quantity"),
                    rs.getDouble("total_amount"),
                    rs.getString("order_status"));
        }
        if (!found) {
            System.out.println("No matching orders found.");
        }
        System.out.println("-----------------------------------------------------------------------------------------------\n");
    }

    public static void displayAllOrders() {
        String sql = "SELECT * FROM orders";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            printOrders(rs);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void searchOrderById(Scanner sc) {
        String sql = "SELECT * FROM orders WHERE order_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            System.out.print("Enter Order ID to search: ");
            int orderId = Integer.parseInt(sc.nextLine().trim());
            pstmt.setInt(1, orderId);

            try (ResultSet rs = pstmt.executeQuery()) {
                printOrders(rs);
            }
        } catch (SQLException | NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void displayOrdersByCustomer(Scanner sc) {
        String sql = "SELECT * FROM orders WHERE LOWER(customer_name) = LOWER(?)";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine().trim();
            pstmt.setString(1, customerName);

            try (ResultSet rs = pstmt.executeQuery()) {
                printOrders(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void updateOrderStatus(Scanner sc) {
        String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            System.out.print("Enter Order ID to update: ");
            int orderId = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Enter New Order Status: ");
            String newStatus = sc.nextLine().trim();

            pstmt.setString(1, newStatus);
            pstmt.setInt(2, orderId);

            int rows = pstmt.executeUpdate();
            System.out.println(rows > 0 ? "Order status updated." : "Order ID not found.");
        } catch (SQLException | NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void displayPendingOrders() {
        String sql = "SELECT * FROM orders WHERE LOWER(order_status) = 'pending'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            printOrders(rs);
        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void deleteCancelledOrder(Scanner sc) {
        String sql = "DELETE FROM orders WHERE order_id = ? AND LOWER(order_status) = 'cancelled'";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            System.out.print("Enter Cancelled Order ID to delete: ");
            int orderId = Integer.parseInt(sc.nextLine().trim());
            pstmt.setInt(1, orderId);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Cancelled order deleted successfully.");
            } else {
                System.out.println("No cancelled order found with that ID.");
            }
        } catch (SQLException | NumberFormatException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            return;
        }

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("=== Online Order Management ===");
                System.out.println("1. Insert new customer order");
                System.out.println("2. Display all orders");
                System.out.println("3. Search order using Order ID");
                System.out.println("4. Display orders for a customer");
                System.out.println("5. Update order status");
                System.out.println("6. Display pending orders");
                System.out.println("7. Delete a cancelled order");
                System.out.println("8. Exit");
                System.out.print("Choose an option: ");

                int choice;
                try {
                    choice = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.\n");
                    continue;
                }

                switch (choice) {
                    case 1 -> insertOrder(sc);
                    case 2 -> displayAllOrders();
                    case 3 -> searchOrderById(sc);
                    case 4 -> displayOrdersByCustomer(sc);
                    case 5 -> updateOrderStatus(sc);
                    case 6 -> displayPendingOrders();
                    case 7 -> deleteCancelledOrder(sc);
                    case 8 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid option.\n");
                }
            }
        }
    }
}
