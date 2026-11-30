package com.smartretail.service;

import com.smartretail.dao.CustomerDAO;
import com.smartretail.interfaces.CustomerOperations;
import com.smartretail.model.Customer;
import java.sql.SQLException;
import java.util.List;

public class CustomerService implements CustomerOperations {
    private final CustomerOperations customerDAO;

    public CustomerService() { this(new CustomerDAO()); }
    public CustomerService(CustomerOperations customerDAO) { this.customerDAO = customerDAO; }

    @Override
    public int addCustomer(Customer customer) throws SQLException {
        validate(customer);
        return customerDAO.addCustomer(customer);
    }

    @Override
    public List<Customer> getAllCustomers() throws SQLException { return customerDAO.getAllCustomers(); }
    @Override
    public Customer getCustomerById(int customerId) throws SQLException { return customerDAO.getCustomerById(customerId); }
    @Override
    public Customer getCustomerByPhone(String phone) throws SQLException { return customerDAO.getCustomerByPhone(phone); }
    @Override
    public List<Customer> getCustomersByCity(String city) throws SQLException { return customerDAO.getCustomersByCity(city); }

    @Override
    public void updateCustomer(Customer customer) throws SQLException {
        validate(customer);
        customerDAO.updateCustomer(customer);
    }

    @Override
    public void deleteCustomer(int customerId) throws SQLException { customerDAO.deleteCustomer(customerId); }

    private void validate(Customer customer) {
        if (customer == null || blank(customer.getCustomerName()) || blank(customer.getPhone())
                || blank(customer.getEmail()) || blank(customer.getCity())) {
            throw new IllegalArgumentException("Customer name, phone, email, and city are required.");
        }
    }

    private boolean blank(String value) { return value == null || value.trim().isEmpty(); }
}
