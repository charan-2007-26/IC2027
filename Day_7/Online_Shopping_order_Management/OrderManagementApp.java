package Day_7.Online_Shopping_order_Management;

import java.sql.*;

public class OrderManagementApp {
    private static final String URL = "jdbc:mysql://localhost:3306/shopping_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
                Customer c1 = new Customer(0, "Aarav Sharma", "aarav@example.com");
                Customer c2 = new Customer(0, "Diya Nair", "diya@example.com");
                insertCustomer(conn, c1);
                insertCustomer(conn, c2);

                Product p1 = new Product(0, "Wireless Mouse", 799.0);
                Product p2 = new Product(0, "Mechanical Keyboard", 2499.0);
                insertProduct(conn, p1);
                insertProduct(conn, p2);

                Order o1 = new Order(0, c1, p1, 2);
                Order o2 = new Order(0, c2, p2, 1);
                insertOrder(conn, o1);
                insertOrder(conn, o2);

                displayOrders(conn);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void insertCustomer(Connection conn, Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (name, email) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, customer.getName());
            ps.setString(2, customer.getEmail());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    customer.setId(rs.getInt(1));
                }
            }
        }
    }

    private static void insertProduct(Connection conn, Product product) throws SQLException {
        String sql = "INSERT INTO products (name, price) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, product.getName());
            ps.setDouble(2, product.getPrice());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    product.setId(rs.getInt(1));
                }
            }
        }
    }

    private static void insertOrder(Connection conn, Order order) throws SQLException {
        String sql = "INSERT INTO orders (customer_id, product_id, quantity, total_amount) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getCustomer().getId());
            ps.setInt(2, order.getProduct().getId());
            ps.setInt(3, order.getQuantity());
            ps.setDouble(4, order.getTotalAmount());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    order.setOrderId(rs.getInt(1));
                }
            }
        }
    }

    private static void displayOrders(Connection conn) throws SQLException {
        String sql = """
                SELECT c.name AS customer_name,
                       p.name AS product_name,
                       o.quantity,
                       o.total_amount
                FROM orders o
                JOIN customers c ON o.customer_id = c.customer_id
                JOIN products p ON o.product_id = p.product_id
                """;
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                String customerName = rs.getString("customer_name");
                String productName = rs.getString("product_name");
                int quantity = rs.getInt("quantity");
                double totalAmount = rs.getDouble("total_amount");
                System.out.println("Customer: " + customerName +
                        " | Product: " + productName +
                        " | Quantity: " + quantity +
                        " | Total: " + totalAmount);
            }
        }
    }
}