package rental;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private static final String URL = setting("VEHICLE_DB_URL", "jdbc:mysql://localhost:3306/vehicle_rental");
    private static final String USER = setting("VEHICLE_DB_USER", "root");
    private static final String PASSWORD = setting("VEHICLE_DB_PASSWORD", "");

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
