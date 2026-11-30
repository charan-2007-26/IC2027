package Day_7.Customer_Directory_Management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Map;
import java.util.TreeMap;

public class CustomerDirectoryApp {
    private static final String URL = setting("CUSTOMER_DIRECTORY_DB_URL", "jdbc:mysql://localhost:3306/directory_db");
    private static final String USER = setting("CUSTOMER_DIRECTORY_DB_USER", "root");
    private static final String PASSWORD = setting("CUSTOMER_DIRECTORY_DB_PASSWORD", "");

    public static void main(String[] args) {
        TreeMap<Integer, Customer> directory = new TreeMap<>();
        try {
            initializeSchema();
            loadCustomersFromDB(directory);

            insertCustomer(directory, new Customer(104, "Rohan Verma", "9845012345", "Delhi"));

            displayAllCustomers(directory);
            searchCustomer(directory, 102);
            displayFirstAndLast(directory);
            updateCustomerPhone(directory, 103, "9000011111");
            displayAllCustomers(directory);
            System.out.println("Total number of customers: " + directory.size());
        } catch (SQLException e) {
            System.err.println("Customer directory operation failed: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS customers (" +
                "customer_id INT PRIMARY KEY, " +
                "customer_name VARCHAR(100) NOT NULL, " +
                "phone_number VARCHAR(30) NOT NULL, " +
                "city VARCHAR(100) NOT NULL)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    private static void insertCustomer(TreeMap<Integer, Customer> directory, Customer customer)
            throws SQLException {
        validateCustomer(customer);
        if (directory.containsKey(customer.getCustomerId())) {
            System.out.println("Customer ID " + customer.getCustomerId() + " already exists.");
            return;
        }

        String sql = "INSERT INTO customers (customer_id, customer_name, phone_number, city) VALUES (?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customer.getCustomerId());
            statement.setString(2, customer.getCustomerName());
            statement.setString(3, customer.getPhoneNumber());
            statement.setString(4, customer.getCity());
            if (statement.executeUpdate() > 0) {
                directory.put(customer.getCustomerId(), customer);
                System.out.println("Inserted customer ID " + customer.getCustomerId() + ".");
            }
        }
    }

    private static void loadCustomersFromDB(TreeMap<Integer, Customer> directory) throws SQLException {
        TreeMap<Integer, Customer> loadedCustomers = new TreeMap<>();
        String sql = "SELECT customer_id, customer_name, phone_number, city FROM customers";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                int id = results.getInt("customer_id");
                loadedCustomers.put(id, new Customer(
                        id,
                        results.getString("customer_name"),
                        results.getString("phone_number"),
                        results.getString("city")));
            }
        }
        directory.clear();
        directory.putAll(loadedCustomers);
    }

    private static void displayAllCustomers(TreeMap<Integer, Customer> directory) {
        System.out.println("--- Customers Sorted by ID ---");
        if (directory.isEmpty()) {
            System.out.println("Directory is empty.");
            return;
        }
        for (Map.Entry<Integer, Customer> entry : directory.entrySet()) {
            System.out.println("Key (" + entry.getKey() + ") -> " + entry.getValue());
        }
    }

    private static void searchCustomer(TreeMap<Integer, Customer> directory, int customerId) {
        System.out.println("--- Search Customer ID: " + customerId + " ---");
        Customer customer = directory.get(customerId);
        if (customer == null) {
            System.out.println("Customer not found.");
        } else {
            System.out.println("Found: " + customer);
        }
    }

    private static void displayFirstAndLast(TreeMap<Integer, Customer> directory) {
        if (directory.isEmpty()) {
            System.out.println("Directory is empty.");
            return;
        }
        System.out.println("--- First & Last Customer ---");
        System.out.println("First: " + directory.firstEntry().getValue());
        System.out.println("Last: " + directory.lastEntry().getValue());
    }

    private static void updateCustomerPhone(TreeMap<Integer, Customer> directory, int customerId, String newPhone)
            throws SQLException {
        if (newPhone == null || newPhone.trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }

        String sql = "UPDATE customers SET phone_number = ? WHERE customer_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, newPhone);
            statement.setInt(2, customerId);
            int rows = statement.executeUpdate();
            if (rows == 0 && !customerExists(connection, customerId)) {
                directory.remove(customerId);
                System.out.println("Customer ID " + customerId + " not found.");
                return;
            }
        }

        Customer customer = directory.get(customerId);
        if (customer != null) {
            customer.setPhoneNumber(newPhone);
            System.out.println("Updated phone for customer ID " + customerId + ".");
        } else {
            loadCustomersFromDB(directory);
            System.out.println("Updated phone for customer ID " + customerId + ".");
        }
    }

    private static boolean customerExists(Connection connection, int customerId) throws SQLException {
        String sql = "SELECT 1 FROM customers WHERE customer_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, customerId);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }

    private static void validateCustomer(Customer customer) {
        if (customer == null) {
            throw new IllegalArgumentException("Customer cannot be null.");
        }
        if (customer.getCustomerId() <= 0) {
            throw new IllegalArgumentException("Customer ID must be greater than zero.");
        }
        if (customer.getCustomerName() == null || customer.getCustomerName().trim().isEmpty()) {
            throw new IllegalArgumentException("Customer name cannot be empty.");
        }
        if (customer.getPhoneNumber() == null || customer.getPhoneNumber().trim().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be empty.");
        }
        if (customer.getCity() == null || customer.getCity().trim().isEmpty()) {
            throw new IllegalArgumentException("City cannot be empty.");
        }
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }
}
