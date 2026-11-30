package Day_7.Employee_Department_Management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL = setting("EMP_DB_URL", "jdbc:mysql://localhost:3306/emp_dept_db");
    private static final String USER = setting("EMP_DB_USER", "root");
    private static final String PASSWORD = setting("EMP_DB_PASSWORD", "Snehithudu@143");

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }
}
