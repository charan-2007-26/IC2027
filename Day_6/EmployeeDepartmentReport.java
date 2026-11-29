package Day_6;

import java.sql.*;
import java.util.Scanner;

public class EmployeeDepartmentReport {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USER = "root";
    private static final String PASSWORD = "Snehithudu@143";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to database successfully.\n");

            // 1. Create the employee table
            createTable(conn);

            // 2. Insert at least 10 employees from different departments
            insertEmployees(conn);

            // 3. Display employees belonging to a selected department
            System.out.print("Enter department name to filter (e.g., IT, HR, Sales, Finance): ");
            String selectedDept = scanner.nextLine();
            displayEmployeesByDepartment(conn, selectedDept);

            // 4. Count employees in each department
            countEmployeesByDepartment(conn);

            // 5. Calculate the average salary of employees
            calculateAverageSalary(conn);

            // 6. Display employees whose salary is above their department average
            displayAboveDepartmentAverage(conn);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Requirement 1: Create employee table
    private static void createTable(Connection conn) throws SQLException {
        String dropSql = "DROP TABLE IF EXISTS employee";
        String createSql = """
                CREATE TABLE employee (
                    emp_id INT PRIMARY KEY AUTO_INCREMENT,
                    emp_name VARCHAR(100) NOT NULL,
                    department VARCHAR(50) NOT NULL,
                    salary DOUBLE NOT NULL
                )
                """;
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(dropSql); // Resets table on each run to avoid duplicate inserts
            stmt.executeUpdate(createSql);
            System.out.println("1. 'employee' table created.");
        }
    }

    // Requirement 2: Insert at least 10 employees from different departments
    private static void insertEmployees(Connection conn) throws SQLException {
        String insertSql = "INSERT INTO employee (emp_name, department, salary) VALUES (?, ?, ?)";
        Object[][] employees = {
                {"Aarav Sharma", "IT", 75000.0},
                {"Priya Patel", "IT", 82000.0},
                {"Rohan Verma", "IT", 68000.0},
                {"Sneha Reddy", "HR", 52000.0},
                {"Vikram Singh", "HR", 58000.0},
                {"Ananya Nair", "Sales", 60000.0},
                {"Karthik Iyer", "Sales", 72000.0},
                {"Meera Joshi", "Sales", 55000.0},
                {"Rahul Das", "Finance", 65000.0},
                {"Divya Menon", "Finance", 78000.0}
        };

        try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
            for (Object[] emp : employees) {
                pstmt.setString(1, (String) emp[0]);
                pstmt.setString(2, (String) emp[1]);
                pstmt.setDouble(3, (Double) emp[2]);
                pstmt.addBatch();
            }
            pstmt.executeBatch();
            System.out.println("2. Inserted 10 employees across departments.\n");
        }
    }

    // Requirement 3: Display employees belonging to a selected department
    private static void displayEmployeesByDepartment(Connection conn, String department) throws SQLException {
        String sql = "SELECT emp_id, emp_name, department, salary FROM employee WHERE department = ?";
        System.out.println("\n--- Employees in " + department + " Department ---");
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, department);
            try (ResultSet rs = pstmt.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.printf("ID: %d | Name: %-15s | Dept: %-8s | Salary: %.2f%n",
                            rs.getInt("emp_id"),
                            rs.getString("emp_name"),
                            rs.getString("department"),
                            rs.getDouble("salary"));
                }
                if (!found) {
                    System.out.println("No employees found in department: " + department);
                }
            }
        }
    }

    // Requirement 4: Count employees in each department
    private static void countEmployeesByDepartment(Connection conn) throws SQLException {
        String sql = "SELECT department, COUNT(*) AS emp_count FROM employee GROUP BY department";
        System.out.println("\n--- Employee Count per Department ---");
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                System.out.printf("Department: %-10s | Count: %d%n",
                        rs.getString("department"),
                        rs.getInt("emp_count"));
            }
        }
    }

    // Requirement 5: Calculate the average salary of employees
    private static void calculateAverageSalary(Connection conn) throws SQLException {
        String overallAvgSql = "SELECT AVG(salary) AS avg_salary FROM employee";
        String deptAvgSql = "SELECT department, AVG(salary) AS avg_salary FROM employee GROUP BY department";

        System.out.println("\n--- Average Salary Report ---");
        try (PreparedStatement pstmt = conn.prepareStatement(overallAvgSql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                System.out.printf("Overall Average Salary: %.2f%n", rs.getDouble("avg_salary"));
            }
        }

        System.out.println("\nAverage Salary by Department:");
        try (PreparedStatement pstmt = conn.prepareStatement(deptAvgSql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                System.out.printf("Department: %-10s | Avg Salary: %.2f%n",
                        rs.getString("department"),
                        rs.getDouble("avg_salary"));
            }
        }
    }

    // Requirement 6: Display employees whose salary is above their department average
    private static void displayAboveDepartmentAverage(Connection conn) throws SQLException {
        String sql = """
                SELECT e.emp_id, e.emp_name, e.department, e.salary
                FROM employee e
                JOIN (
                    SELECT department, AVG(salary) AS dept_avg
                    FROM employee
                    GROUP BY department
                ) d ON e.department = d.department
                WHERE e.salary > d.dept_avg
                """;

        System.out.println("\n--- Employees Earning Above Department Average ---");
        try (PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                System.out.printf("ID: %d | Name: %-15s | Dept: %-8s | Salary: %.2f%n",
                        rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("department"),
                        rs.getDouble("salary"));
            }
        }
    }
}
