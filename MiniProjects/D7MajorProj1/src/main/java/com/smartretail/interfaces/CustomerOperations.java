package com.smartretail.interfaces;

import com.smartretail.model.Customer;
import java.sql.SQLException;
import java.util.List;

public interface CustomerOperations {
    int addCustomer(Customer customer) throws SQLException;
    List<Customer> getAllCustomers() throws SQLException;
    Customer getCustomerById(int customerId) throws SQLException;
    Customer getCustomerByPhone(String phone) throws SQLException;
    List<Customer> getCustomersByCity(String city) throws SQLException;
    void updateCustomer(Customer customer) throws SQLException;
    void deleteCustomer(int customerId) throws SQLException;
}
