package Day_6;

import java.sql.*;

public class CustomerPurchaseReport {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "Snehithudu@143";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD)) {
            System.out.println("Connected to database successfully!\n");

            // 1. Create all three tables
            createTables(conn);

            // 2, 3, 4. Insert records into customers, products, and orders
            insertRecords(conn);

            // 5. Retrieve customer names with their purchased products
            getCustomerPurchases(conn);

            // 6. Display product names, quantities, and total amounts
            getProductOrderTotals(conn);

            // 7. Display all customers, including those without orders
            getAllCustomersWithOrders(conn);

            // 8. Display the total number of orders for each customer
            getCustomerOrderCounts(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 1. Create tables (drops existing ones first so you can re-run cleanly)
    private static void createTables(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DROP TABLE IF EXISTS orders");
            stmt.executeUpdate("DROP TABLE IF EXISTS products");
            stmt.executeUpdate("DROP TABLE IF EXISTS customers");

            String createCustomers = """
                CREATE TABLE customers (
                    customer_id INT PRIMARY KEY AUTO_INCREMENT,
                    customer_name VARCHAR(100) NOT NULL,
                    email VARCHAR(100)
                )
            """;

            String createProducts = """
                CREATE TABLE products (
                    product_id INT PRIMARY KEY AUTO_INCREMENT,
                    product_name VARCHAR(100) NOT NULL,
                    price DECIMAL(10, 2) NOT NULL
                )
            """;

            String createOrders = """
                CREATE TABLE orders (
                    order_id INT PRIMARY KEY AUTO_INCREMENT,
                    customer_id INT,
                    product_id INT,
                    quantity INT NOT NULL,
                    order_date DATE,
                    FOREIGN KEY (customer_id) REFERENCES customers(customer_id),
                    FOREIGN KEY (product_id) REFERENCES products(product_id)
                )
            """;

            stmt.executeUpdate(createCustomers);
            stmt.executeUpdate(createProducts);
            stmt.executeUpdate(createOrders);
            System.out.println("1. All three tables created successfully.");
        }
    }

    // 2, 3, 4. Insert sample records using PreparedStatement
    private static void insertRecords(Connection conn) throws SQLException {
        // Insert Customers
        String insertCustomer = "INSERT INTO customers (customer_name, email) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(insertCustomer)) {
            Object[][] customers = {
                {"Arjun Reddy", "arjun@example.com"},
                {"Priya Sharma", "priya@example.com"},
                {"Rahul Verma", "rahul@example.com"} // Customer with no orders
            };
            for (Object[] c : customers) {
                ps.setString(1, (String) c[0]);
                ps.setString(2, (String) c[1]);
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("2. Customer records inserted.");
        }

        // Insert Products
        String insertProduct = "INSERT INTO products (product_name, price) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(insertProduct)) {
            Object[][] products = {
                {"Laptop", 65000.00},
                {"Wireless Mouse", 1200.00},
                {"Mechanical Keyboard", 3500.00}
            };
            for (Object[] p : products) {
                ps.setString(1, (String) p[0]);
                ps.setDouble(2, (Double) p[1]);
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("3. Product records inserted.");
        }

        // Insert Orders
        String insertOrder = "INSERT INTO orders (customer_id, product_id, quantity, order_date) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(insertOrder)) {
            Object[][] orders = {
                {1, 1, 1, Date.valueOf("2026-11-25")}, // Arjun bought 1 Laptop
                {1, 2, 2, Date.valueOf("2026-11-26")}, // Arjun bought 2 Mice
                {2, 3, 1, Date.valueOf("2026-11-27")}  // Priya bought 1 Keyboard
            };
            for (Object[] o : orders) {
                ps.setInt(1, (Integer) o[0]);
                ps.setInt(2, (Integer) o[1]);
                ps.setInt(3, (Integer) o[2]);
                ps.setDate(4, (Date) o[3]);
                ps.addBatch();
            }
            ps.executeBatch();
            System.out.println("4. Order records inserted.\n");
        }
    }

    // 5. Retrieve customer names with their purchased products
    private static void getCustomerPurchases(Connection conn) throws SQLException {
        String query = """
            SELECT c.customer_name, p.product_name
            FROM customers c
            INNER JOIN orders o ON c.customer_id = o.customer_id
            INNER JOIN products p ON o.product_id = p.product_id
        """;

        System.out.println("--- 5. Customer Names & Purchased Products ---");
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.printf("Customer: %-15s | Product: %s%n",
                        rs.getString("customer_name"),
                        rs.getString("product_name"));
            }
        }
        System.out.println();
    }

    // 6. Display product names, quantities, and total amounts
    private static void getProductOrderTotals(Connection conn) throws SQLException {
        String query = """
            SELECT p.product_name, o.quantity, (p.price * o.quantity) AS total_amount
            FROM orders o
            INNER JOIN products p ON o.product_id = p.product_id
        """;

        System.out.println("--- 6. Product Names, Quantities & Total Amounts ---");
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.printf("Product: %-20s | Qty: %-3d | Total: %.2f%n",
                        rs.getString("product_name"),
                        rs.getInt("quantity"),
                        rs.getDouble("total_amount"));
            }
        }
        System.out.println();
    }

    // 7. Display all customers, including those without orders
    private static void getAllCustomersWithOrders(Connection conn) throws SQLException {
        String query = """
            SELECT c.customer_name, o.order_id, p.product_name
            FROM customers c
            LEFT JOIN orders o ON c.customer_id = o.customer_id
            LEFT JOIN products p ON o.product_id = p.product_id
        """;

        System.out.println("--- 7. All Customers (Including Without Orders) ---");
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String product = rs.getString("product_name");
                System.out.printf("Customer: %-15s | Purchased: %s%n",
                        rs.getString("customer_name"),
                        (product != null ? product : "No Orders Yet"));
            }
        }
        System.out.println();
    }

    // 8. Display the total number of orders for each customer
    private static void getCustomerOrderCounts(Connection conn) throws SQLException {
        String query = """
            SELECT c.customer_name, COUNT(o.order_id) AS total_orders
            FROM customers c
            LEFT JOIN orders o ON c.customer_id = o.customer_id
            GROUP BY c.customer_id, c.customer_name
        """;

        System.out.println("--- 8. Total Orders Per Customer ---");
        try (PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.printf("Customer: %-15s | Total Orders: %d%n",
                        rs.getString("customer_name"),
                        rs.getInt("total_orders"));
            }
        }
        System.out.println();
    }
}
