package Day_7.Employee_Salary_Ranking;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collections;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class EmployeeSalaryRanking {
    private static final String URL = setting("EMPLOYEE_RANKING_DB_URL", "jdbc:mysql://localhost:3306/company_db");
    private static final String USER = setting("EMPLOYEE_RANKING_DB_USER", "root");
    private static final String PASSWORD = setting("EMPLOYEE_RANKING_DB_PASSWORD", "");

    public static void main(String[] args) {
        try {
            initializeSchema();
            runRanking();
        } catch (SQLException e) {
            System.err.println("Employee salary operation failed: " + e.getMessage());
        }
    }

    private static void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS employees (" +
                "employee_id INT PRIMARY KEY, " +
                "employee_name VARCHAR(100) NOT NULL, " +
                "department VARCHAR(100) NOT NULL, " +
                "salary DECIMAL(12, 2) NOT NULL)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    private static void runRanking() throws SQLException {
        TreeMap<Integer, Double> salaryMap = new TreeMap<>();
        String selectSql = "SELECT employee_id, salary FROM employees ORDER BY employee_id";

        try (Connection connection = getConnection();
             Scanner scanner = new Scanner(System.in)) {
            try (PreparedStatement statement = connection.prepareStatement(selectSql);
                 ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    salaryMap.put(results.getInt("employee_id"), results.getDouble("salary"));
                }
            }

            displaySalaries(salaryMap);
            int searchId = readPositiveInt(scanner, "\nEnter employee ID to search salary: ");
            if (salaryMap.containsKey(searchId)) {
                System.out.println("Salary for ID " + searchId + ": " + salaryMap.get(searchId));
            } else {
                System.out.println("Employee ID not found.");
            }

            displaySalaryStatistics(salaryMap);
            displayEmployeesAbove(salaryMap, 50000.0);

            int updateId = readPositiveInt(scanner, "\nEnter employee ID to update salary: ");
            double newSalary = readSalary(scanner);
            if (updateSalary(connection, salaryMap, updateId, newSalary)) {
                System.out.println("Salary updated in MySQL and TreeMap.");
            } else {
                System.out.println("Employee ID not found in database.");
            }

            System.out.println("\nAll employee salary records (sorted by ID):");
            displaySalaries(salaryMap);
        }
    }

    private static void displaySalaries(TreeMap<Integer, Double> salaryMap) {
        if (salaryMap.isEmpty()) {
            System.out.println("No employee salary records found.");
            return;
        }
        System.out.println("Salaries in ascending employee ID order:");
        for (Map.Entry<Integer, Double> entry : salaryMap.entrySet()) {
            System.out.println("ID: " + entry.getKey() + " -> Salary: " + entry.getValue());
        }
    }

    private static void displaySalaryStatistics(TreeMap<Integer, Double> salaryMap) {
        if (salaryMap.isEmpty()) {
            System.out.println("\nNo salary statistics available.");
            return;
        }

        double sum = 0.0;
        for (double salary : salaryMap.values()) {
            sum += salary;
        }
        System.out.println("\nHighest Salary: " + Collections.max(salaryMap.values()));
        System.out.println("Lowest Salary: " + Collections.min(salaryMap.values()));
        System.out.println("Average Salary: " + sum / salaryMap.size());
    }

    private static void displayEmployeesAbove(TreeMap<Integer, Double> salaryMap, double threshold) {
        System.out.println("\nEmployees earning above " + threshold + ":");
        boolean found = false;
        for (Map.Entry<Integer, Double> entry : salaryMap.entrySet()) {
            if (entry.getValue() > threshold) {
                System.out.println("ID: " + entry.getKey() + " -> Salary: " + entry.getValue());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees meet the threshold.");
        }
    }

    private static boolean updateSalary(
            Connection connection,
            TreeMap<Integer, Double> salaryMap,
            int employeeId,
            double newSalary) throws SQLException {
        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, newSalary);
            statement.setInt(2, employeeId);
            int rows = statement.executeUpdate();
            if (rows == 0 && !employeeExists(connection, employeeId)) {
                salaryMap.remove(employeeId);
                return false;
            }
        }
        salaryMap.put(employeeId, newSalary);
        return true;
    }

    private static boolean employeeExists(Connection connection, int employeeId) throws SQLException {
        String sql = "SELECT 1 FROM employees WHERE employee_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employeeId);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid positive integer.");
                continue;
            }
            System.out.println("Value must be greater than zero.");
        }
    }

    private static double readSalary(Scanner scanner) {
        while (true) {
            System.out.print("Enter new salary: ");
            try {
                double salary = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(salary) && salary >= 0) {
                    return salary;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid non-negative salary.");
                continue;
            }
            System.out.println("Salary must be a finite non-negative amount.");
        }
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }
}
