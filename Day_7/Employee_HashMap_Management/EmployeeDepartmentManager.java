package Day_7.Employee_HashMap_Management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Scanner;

public class EmployeeDepartmentManager {
    private static final String URL = setting("EMPLOYEE_HASHMAP_DB_URL", "jdbc:mysql://localhost:3306/company_db");
    private static final String USER = setting("EMPLOYEE_HASHMAP_DB_USER", "root");
    private static final String PASSWORD = setting("EMPLOYEE_HASHMAP_DB_PASSWORD", "");

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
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

    private static void loadEmployeesFromDB(HashMap<Integer, Employee> map) throws SQLException {
        HashMap<Integer, Employee> loadedEmployees = new HashMap<>();
        String sql = "SELECT employee_id, employee_name, department, salary FROM employees";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                int id = results.getInt("employee_id");
                loadedEmployees.put(id, new Employee(
                        id,
                        results.getString("employee_name"),
                        results.getString("department"),
                        results.getDouble("salary")));
            }
        }
        map.clear();
        map.putAll(loadedEmployees);
    }

    private static void insertEmployee(HashMap<Integer, Employee> map, Employee employee) throws SQLException {
        validateEmployee(employee);
        String sql = "INSERT INTO employees (employee_id, employee_name, department, salary) VALUES (?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, employee.getEmployeeId());
            statement.setString(2, employee.getEmployeeName());
            statement.setString(3, employee.getDepartment());
            statement.setDouble(4, employee.getSalary());
            if (statement.executeUpdate() > 0) {
                map.put(employee.getEmployeeId(), employee);
                System.out.println("Inserted employee ID " + employee.getEmployeeId());
            }
        }
    }

    private static void displayAllEmployees(HashMap<Integer, Employee> map) {
        if (map.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }
        for (Map.Entry<Integer, Employee> entry : map.entrySet()) {
            System.out.println("Key (" + entry.getKey() + ") -> " + entry.getValue());
        }
    }

    private static void searchEmployeeById(HashMap<Integer, Employee> map, int id) {
        Employee employee = map.get(id);
        if (employee != null) {
            System.out.println("Found: " + employee);
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    private static void checkEmployeeExists(HashMap<Integer, Employee> map, int id) {
        if (map.containsKey(id)) {
            System.out.println("Employee ID " + id + " exists.");
        } else {
            System.out.println("Employee ID " + id + " does not exist.");
        }
    }

    private static boolean updateSalary(HashMap<Integer, Employee> map, int id, double newSalary)
            throws SQLException {
        validateSalary(newSalary);
        if (!map.containsKey(id)) {
            return false;
        }

        String sql = "UPDATE employees SET salary = ? WHERE employee_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, newSalary);
            statement.setInt(2, id);
            int rows = statement.executeUpdate();
            if (rows == 0 && !employeeExists(connection, id)) {
                map.remove(id);
                return false;
            }
        }

        map.get(id).setSalary(newSalary);
        return true;
    }

    private static boolean removeEmployee(HashMap<Integer, Employee> map, int id) throws SQLException {
        if (!map.containsKey(id)) {
            return false;
        }

        String sql = "DELETE FROM employees WHERE employee_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            if (statement.executeUpdate() == 0) {
                map.remove(id);
                return false;
            }
        }
        map.remove(id);
        return true;
    }

    private static void displayByDepartment(HashMap<Integer, Employee> map, String targetDepartment) {
        boolean found = false;
        for (Employee employee : map.values()) {
            if (employee.getDepartment().equalsIgnoreCase(targetDepartment)) {
                System.out.println(employee);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No employees found in department: " + targetDepartment);
        }
    }

    private static boolean employeeExists(Connection connection, int id) throws SQLException {
        String sql = "SELECT 1 FROM employees WHERE employee_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }

    private static void validateEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null.");
        }
        if (employee.getEmployeeId() <= 0) {
            throw new IllegalArgumentException("Employee ID must be greater than zero.");
        }
        if (employee.getEmployeeName() == null || employee.getEmployeeName().trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty.");
        }
        if (employee.getDepartment() == null || employee.getDepartment().trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
        validateSalary(employee.getSalary());
    }

    private static void validateSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) {
            throw new IllegalArgumentException("Salary must be a finite non-negative amount.");
        }
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }

    public static void main(String[] args) {
        HashMap<Integer, Employee> employeeMap = new HashMap<>();
        try {
            initializeSchema();
            loadEmployeesFromDB(employeeMap);
        } catch (SQLException e) {
            System.err.println("Could not initialize employee records: " + e.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Choose option: ");
                try {
                    switch (choice) {
                        case 1 -> insertEmployee(employeeMap, readEmployee(scanner));
                        case 2 -> displayAllEmployees(employeeMap);
                        case 3 -> searchEmployeeById(employeeMap, readPositiveInt(scanner, "Enter ID to search: "));
                        case 4 -> checkEmployeeExists(employeeMap, readPositiveInt(scanner, "Enter ID to check: "));
                        case 5 -> updateEmployeeSalary(scanner, employeeMap);
                        case 6 -> deleteEmployee(scanner, employeeMap);
                        case 7 -> displayByDepartment(employeeMap,
                                readNonEmptyString(scanner, "Enter Department: "));
                        case 8 -> {
                            loadEmployeesFromDB(employeeMap);
                            System.out.println("Reloaded records from database.");
                        }
                        case 9 -> running = false;
                        default -> System.out.println("Invalid choice. Select an option from 1 to 9.");
                    }
                } catch (SQLException e) {
                    System.err.println("Database operation failed: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                System.out.println();
            }
        }
        System.out.println("Exiting Employee Department Manager.");
    }

    private static void printMenu() {
        System.out.println("===== EMPLOYEE DEPARTMENT MANAGER =====");
        System.out.println("1. Insert employee");
        System.out.println("2. Display all employees");
        System.out.println("3. Search employee by ID");
        System.out.println("4. Check whether employee ID exists");
        System.out.println("5. Update employee salary");
        System.out.println("6. Remove employee");
        System.out.println("7. Display employees by department");
        System.out.println("8. Reload from database");
        System.out.println("9. Exit");
    }

    private static Employee readEmployee(Scanner scanner) {
        int id = readPositiveInt(scanner, "Employee ID: ");
        String name = readNonEmptyString(scanner, "Employee name: ");
        String department = readNonEmptyString(scanner, "Department: ");
        double salary = readSalary(scanner, "Salary: ");
        return new Employee(id, name, department, salary);
    }

    private static void updateEmployeeSalary(Scanner scanner, HashMap<Integer, Employee> map)
            throws SQLException {
        int id = readPositiveInt(scanner, "Employee ID: ");
        double salary = readSalary(scanner, "New salary: ");
        System.out.println(updateSalary(map, id, salary)
                ? "Updated salary for ID " + id + "."
                : "Employee ID " + id + " not found.");
    }

    private static void deleteEmployee(Scanner scanner, HashMap<Integer, Employee> map) throws SQLException {
        int id = readPositiveInt(scanner, "Employee ID to remove: ");
        System.out.println(removeEmployee(map, id)
                ? "Removed employee ID " + id + "."
                : "Employee ID " + id + " not found.");
    }

    private static double readSalary(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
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

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be greater than zero.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty.");
        }
    }
}
