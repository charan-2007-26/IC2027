package ordermgmt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

public class OrderManagementApp {
    private static final String URL = setting("ORDER_MGMT_DB_URL", "jdbc:mysql://localhost:3306/order_db");
    private static final String USER = setting("ORDER_MGMT_DB_USER", "root");
    private static final String PASSWORD = setting("ORDER_MGMT_DB_PASSWORD", "");

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS orders (" +
                "order_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "customer_name VARCHAR(120) NOT NULL, " +
                "product_name VARCHAR(150) NOT NULL, " +
                "total_amount DECIMAL(12, 2) NOT NULL, " +
                "order_status VARCHAR(30) NOT NULL)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    public static int insertOrder(Order order) throws SQLException {
        validateOrder(order);
        String sql = "INSERT INTO orders (customer_name, product_name, total_amount, order_status) " +
                "VALUES (?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setString(1, order.getCustomerName());
            statement.setString(2, order.getProductName());
            statement.setDouble(3, order.getTotalAmount());
            statement.setString(4, order.getOrderStatus());
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    int generatedId = keys.getInt(1);
                    order.setOrderId(generatedId);
                    return generatedId;
                }
            }
        }
        throw new SQLException("The database did not return a generated order ID.");
    }

    public static LinkedHashMap<Integer, Order> fetchAllOrders() throws SQLException {
        LinkedHashMap<Integer, Order> orderMap = new LinkedHashMap<>();
        String sql = "SELECT order_id, customer_name, product_name, total_amount, order_status " +
                "FROM orders ORDER BY order_id ASC";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Order order = new Order(
                        results.getInt("order_id"),
                        results.getString("customer_name"),
                        results.getString("product_name"),
                        results.getDouble("total_amount"),
                        results.getString("order_status"));
                orderMap.put(order.getOrderId(), order);
            }
        }
        return orderMap;
    }

    public static boolean updateOrderStatus(int orderId, String newStatus) throws SQLException {
        if (newStatus == null || newStatus.trim().isEmpty()) {
            throw new IllegalArgumentException("Order status cannot be empty.");
        }
        String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, newStatus.trim());
            statement.setInt(2, orderId);
            return statement.executeUpdate() > 0;
        }
    }

    public static boolean deleteOrder(int orderId) throws SQLException {
        String sql = "DELETE FROM orders WHERE order_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, orderId);
            return statement.executeUpdate() > 0;
        }
    }

    private static void displayOrdersMap(Map<Integer, Order> orderMap) {
        if (orderMap.isEmpty()) {
            System.out.println("No orders found.");
            return;
        }
        for (Map.Entry<Integer, Order> entry : orderMap.entrySet()) {
            System.out.println("Key [" + entry.getKey() + "] -> " + entry.getValue());
        }
    }

    private static void displayPendingQueue(LinkedList<Order> pendingOrders) {
        if (pendingOrders.isEmpty()) {
            System.out.println("No pending orders.");
            return;
        }
        for (Order order : pendingOrders) {
            System.out.println(order);
        }
    }

    private static LinkedList<Order> getPendingOrders(LinkedHashMap<Integer, Order> orderMap) {
        LinkedList<Order> pendingOrders = new LinkedList<>();
        for (Order order : orderMap.values()) {
            if ("PENDING".equalsIgnoreCase(order.getOrderStatus())) {
                pendingOrders.add(order);
            }
        }
        return pendingOrders;
    }

    private static void validateOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order cannot be null.");
        }
        if (order.getCustomerName() == null || order.getCustomerName().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        if (order.getProductName() == null || order.getProductName().trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        if (!Double.isFinite(order.getTotalAmount()) || order.getTotalAmount() < 0) {
            throw new IllegalArgumentException("Total amount must be a finite non-negative value.");
        }
        if (order.getOrderStatus() == null || order.getOrderStatus().trim().isEmpty()) {
            throw new IllegalArgumentException("Order status cannot be empty.");
        }
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }

    public static void main(String[] args) {
        try {
            initializeSchema();

            Order newOrder = new Order(0, "Karthik", "Webcam HD", 1599.00, "PENDING");
            insertOrder(newOrder);
            System.out.println("Inserted order ID " + newOrder.getOrderId() + ".");

            LinkedHashMap<Integer, Order> orderMap = fetchAllOrders();
            System.out.println("--- All Orders (Insertion Order via LinkedHashMap) ---");
            displayOrdersMap(orderMap);

            LinkedList<Order> pendingOrders = getPendingOrders(orderMap);
            System.out.println("\n--- Pending Orders ---");
            displayPendingQueue(pendingOrders);

            if (!pendingOrders.isEmpty()) {
                Order nextOrder = pendingOrders.getFirst();
                if (updateOrderStatus(nextOrder.getOrderId(), "PROCESSED")) {
                    pendingOrders.removeFirst();
                    nextOrder.setOrderStatus("PROCESSED");
                    orderMap.put(nextOrder.getOrderId(), nextOrder);
                    System.out.println("\n--- Processed First Order ---");
                    System.out.println(nextOrder);
                } else {
                    System.out.println("Order no longer exists; it was not processed.");
                    orderMap.remove(nextOrder.getOrderId());
                    pendingOrders.removeFirst();
                }
            }

            System.out.println("\n--- Remaining Pending Orders ---");
            displayPendingQueue(pendingOrders);
        } catch (SQLException e) {
            System.err.println("Order management operation failed: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }
}
