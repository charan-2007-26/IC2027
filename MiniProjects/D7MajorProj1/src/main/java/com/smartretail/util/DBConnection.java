package com.smartretail.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/retail_store";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        String url = System.getenv("RETAIL_DB_URL");
        String user = System.getenv("RETAIL_DB_USER");
        String password = System.getenv("RETAIL_DB_PASSWORD");
        return DriverManager.getConnection(
                url == null || url.trim().isEmpty() ? DEFAULT_URL : url,
                user == null ? "root" : user,
                password == null ? "" : password);
    }
}
