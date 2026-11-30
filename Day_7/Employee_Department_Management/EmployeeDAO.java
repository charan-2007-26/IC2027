package Day_7.Employee_Department_Management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EmployeeDAO {
    public void initializeSchema() throws SQLException {
        String createDepartments = "CREATE TABLE IF NOT EXISTS departments (" +
                "dept_id INT PRIMARY KEY, " +
                "dept_name VARCHAR(100) NOT NULL UNIQUE)";
        String createEmployees = "CREATE TABLE IF NOT EXISTS employees (" +
                "emp_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "emp_name VARCHAR(100) NOT NULL, " +
                "role VARCHAR(30) NOT NULL, " +
                "salary DECIMAL(12, 2) NOT NULL, " +
                "dept_id INT NOT NULL, " +
                "FOREIGN KEY (dept_id) REFERENCES departments(dept_id))";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement departments = connection.prepareStatement(createDepartments);
             PreparedStatement employees = connection.prepareStatement(createEmployees)) {
            departments.executeUpdate();
            employees.executeUpdate();
        }
    }

    public void insertDepartment(Department department) throws SQLException {
        String sql = "INSERT INTO departments (dept_id, dept_name) VALUES (?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, department.getDeptId());
            statement.setString(2, department.getDeptName());
            statement.executeUpdate();
        }
    }

    public void insertEmployee(Employee employee) throws SQLException {
        String sql = "INSERT INTO employees (emp_name, role, salary, dept_id) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, employee.getEmpName());
            statement.setString(2, employee.getRole());
            statement.setDouble(3, employee.getSalary());
            statement.setInt(4, employee.getDeptId());
            statement.executeUpdate();
        }
    }

    public Employee searchEmployeeById(int empId) throws SQLException {
        String sql = "SELECT emp_id, emp_name, role, salary, dept_id FROM employees WHERE emp_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, empId);
            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                    return createEmployeeByRole(
                            results.getInt("emp_id"),
                            results.getString("emp_name"),
                            results.getString("role"),
                            results.getDouble("salary"),
                            results.getInt("dept_id"));
                }
            }
        }
        return null;
    }

    public void displayEmployeesDepartmentWise() throws SQLException {
        String sql = "SELECT d.dept_id, d.dept_name, e.emp_id, e.emp_name, e.role, e.salary " +
                "FROM departments d LEFT JOIN employees e ON d.dept_id = e.dept_id " +
                "ORDER BY d.dept_name, e.emp_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            int currentDeptId = Integer.MIN_VALUE;
            while (results.next()) {
                int deptId = results.getInt("dept_id");
                if (deptId != currentDeptId) {
                    currentDeptId = deptId;
                    System.out.println("\n--- Department: " + results.getString("dept_name") + " ---");
                }
                int empId = results.getInt("emp_id");
                if (!results.wasNull()) {
                    System.out.printf("ID: %d | Name: %s | Role: %s | Salary: %.2f%n",
                            empId,
                            results.getString("emp_name"),
                            results.getString("role"),
                            results.getDouble("salary"));
                }
            }
        }
    }

    public void displayEmployeesWithDepartments() throws SQLException {
        String sql = "SELECT e.emp_id, e.emp_name, d.dept_name " +
                "FROM employees e INNER JOIN departments d ON e.dept_id = d.dept_id " +
                "ORDER BY d.dept_name, e.emp_name";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                System.out.printf("ID: %d | Employee: %s | Department: %s%n",
                        results.getInt("emp_id"),
                        results.getString("emp_name"),
                        results.getString("dept_name"));
            }
        }
    }

    public void displayAllBonusesPolymorphic() throws SQLException {
        String sql = "SELECT emp_id, emp_name, role, salary, dept_id FROM employees ORDER BY emp_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Employee employee = createEmployeeByRole(
                        results.getInt("emp_id"),
                        results.getString("emp_name"),
                        results.getString("role"),
                        results.getDouble("salary"),
                        results.getInt("dept_id"));
                System.out.printf("%s (%s) Bonus: %.2f%n",
                        employee.getEmpName(), employee.getRole(), employee.calculateBonus());
            }
        }
    }

    private Employee createEmployeeByRole(int id, String name, String role, double salary, int deptId) {
        return switch (role) {
            case "Developer" -> new Developer(id, name, salary, deptId);
            case "Tester" -> new Tester(id, name, salary, deptId);
            case "Manager" -> new Manager(id, name, salary, deptId);
            default -> new Employee(id, name, role, salary, deptId);
        };
    }
}
