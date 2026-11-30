package com.smartretail.dao;

import com.smartretail.interfaces.CustomerOperations;
import com.smartretail.model.Customer;
import com.smartretail.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO implements CustomerOperations {
    @Override
    public int addCustomer(Customer customer) throws SQLException {
        String sql = "INSERT INTO customers (customer_name, phone, email, city) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            bindCustomer(statement, customer);
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (!keys.next()) throw new SQLException("Creating customer did not return an ID.");
                return keys.getInt(1);
            }
        }
    }

    @Override
    public List<Customer> getAllCustomers() throws SQLException {
        return queryCustomers("SELECT * FROM customers ORDER BY customer_id", null);
    }

    @Override
    public Customer getCustomerById(int customerId) throws SQLException {
        List<Customer> result = queryCustomers("SELECT * FROM customers WHERE customer_id = ?", customerId);
        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public Customer getCustomerByPhone(String phone) throws SQLException {
        List<Customer> result = queryCustomers("SELECT * FROM customers WHERE phone = ?", phone);
        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public List<Customer> getCustomersByCity(String city) throws SQLException {
        return queryCustomers("SELECT * FROM customers WHERE LOWER(city) = LOWER(?) ORDER BY customer_name", city);
    }

    @Override
    public void updateCustomer(Customer customer) throws SQLException {
        String sql = "UPDATE customers SET customer_name = ?, phone = ?, email = ?, city = ? WHERE customer_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            bindCustomer(statement, customer);
            statement.setInt(5, customer.getCustomerId());
            if (statement.executeUpdate() == 0) throw new SQLException("Customer " + customer.getCustomerId() + " was not found.");
        }
    }

    @Override
    public void deleteCustomer(int customerId) throws SQLException {
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement("DELETE FROM customers WHERE customer_id = ?")) {
            statement.setInt(1, customerId);
            if (statement.executeUpdate() == 0) throw new SQLException("Customer " + customerId + " was not found.");
        }
    }

    private List<Customer> queryCustomers(String sql, Object parameter) throws SQLException {
        List<Customer> customers = new ArrayList<>();
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            if (parameter != null) statement.setObject(1, parameter);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    customers.add(new Customer(result.getInt("customer_id"), result.getString("customer_name"),
                            result.getString("phone"), result.getString("email"), result.getString("city")));
                }
            }
        }
        return customers;
    }

    private void bindCustomer(PreparedStatement statement, Customer customer) throws SQLException {
        statement.setString(1, customer.getCustomerName());
        statement.setString(2, customer.getPhone());
        statement.setString(3, customer.getEmail());
        statement.setString(4, customer.getCity());
    }
}
