package Day_7.Banking_System;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BankAccountDAO {

    public boolean insertAccount(BankAccount account) {
        String sql = "INSERT INTO bank_accounts (accountId, customerName, accountType, balance) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, account.getAccountId());
            pstmt.setString(2, account.getCustomerName());
            pstmt.setString(3, account.getAccountType());
            pstmt.setDouble(4, account.getBalance());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error inserting account: " + e.getMessage());
            return false;
        }
    }

    public BankAccount getAccountById(int accountId) {
        String sql = "SELECT accountId, customerName, accountType, balance FROM bank_accounts WHERE accountId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, accountId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("accountId");
                    String name = rs.getString("customerName");
                    String type = rs.getString("accountType");
                    double balance = rs.getDouble("balance");

                    if ("Savings".equalsIgnoreCase(type)) {
                        return new SavingsAccount(id, name, balance);
                    } else if ("Current".equalsIgnoreCase(type)) {
                        return new CurrentAccount(id, name, balance);
                    } else {
                        return new BankAccount(id, name, type, balance);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error retrieving account: " + e.getMessage());
        }
        return null;
    }

    public boolean updateBalance(int accountId, double newBalance) {
        String sql = "UPDATE bank_accounts SET balance = ? WHERE accountId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, newBalance);
            pstmt.setInt(2, accountId);

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating balance: " + e.getMessage());
            return false;
        }
    }
}