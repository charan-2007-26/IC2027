package Day_7.Employee_Salary_Management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String url="jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String username="root";
    private static final String password="Snehithudu@143";
    
    //method to get database connection
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
