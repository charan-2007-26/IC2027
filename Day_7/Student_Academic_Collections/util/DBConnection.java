package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL = setting(
            "STUDENT_ACADEMIC_DB_URL", "jdbc:mysql://localhost:3306/student_academic_db");
    private static final String USER = setting("STUDENT_ACADEMIC_DB_USER", "root");
    private static final String PASSWORD = setting("STUDENT_ACADEMIC_DB_PASSWORD", "");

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
