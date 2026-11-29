package Day_6.EmployeeManagement;


import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class EmployeeService {

    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    public String addEmployee(int id,String name, String department, double salary) {
        
        if (name == null || name.trim().isEmpty()) {
            return "Failed: Employee name cannot be empty.";
        }
        if (department == null || department.trim().isEmpty()) {
            return "Failed: Department cannot be empty.";
        }
        if (salary <= 0) {
            return "Failed: Salary must be greater than 0.";
        }

        Employee emp = new Employee(id,name.trim(), department.trim(), salary);
        try {
            boolean inserted = employeeDAO.addEmployee(emp);
            return inserted ? "Success: Employee added." : "Failed: Could not add employee.";
        } catch (SQLException e) {
            return "Database Error while adding employee: " + e.getMessage();
        }
    }

    public List<Employee> getAllEmployees() {
        try {
            return employeeDAO.getAllEmployees();
        } catch (SQLException e) {
            System.out.println("Database Error while fetching employees: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Employee searchEmployeeById(int id) {
        if (id <= 0) {
            System.out.println("Invalid ID: Employee ID must be a positive number.");
            return null;
        }
        try {
            return employeeDAO.searchEmployeeById(id);
        } catch (SQLException e) {
            System.out.println("Database Error while searching employee: " + e.getMessage());
            return null;
        }
    }

    public String updateEmployeeDetails(int id, String name, String department) {
        if (id <= 0) {
            return "Failed: Employee ID must be a positive number.";
        }
        if (name == null || name.trim().isEmpty() || department == null || department.trim().isEmpty()) {
            return "Failed: Name and department cannot be empty.";
        }

        try {
            boolean updated = employeeDAO.updateEmployeeDetails(id, name.trim(), department.trim());
            return updated ? "Success: Employee details updated." : "Failed: No employee found with ID " + id + ".";
        } catch (SQLException e) {
            return "Database Error while updating details: " + e.getMessage();
        }
    }

    public String updateEmployeeSalary(int id, double salary) {
        if (id <= 0) {
            return "Failed: Employee ID must be a positive number.";
        }
        if (salary <= 0) {
            return "Failed: Salary must be greater than 0.";
        }

        try {
            boolean updated = employeeDAO.updateEmployeeSalary(id, salary);
            return updated ? "Success: Employee salary updated." : "Failed: No employee found with ID " + id + ".";
        } catch (SQLException e) {
            return "Database Error while updating salary: " + e.getMessage();
        }
    }

    public String deleteEmployee(int id) {
        if (id <= 0) {
            return "Failed: Employee ID must be a positive number.";
        }

        try {
            boolean deleted = employeeDAO.deleteEmployee(id);
            return deleted ? "Success: Employee deleted." : "Failed: No employee found with ID " + id + ".";
        } catch (SQLException e) {
            return "Database Error while deleting employee: " + e.getMessage();
        }
    }

    public List<Employee> getEmployeesByDepartment(String department) {
        if (department == null || department.trim().isEmpty()) {
            System.out.println("Invalid Department: Department cannot be empty.");
            return Collections.emptyList();
        }
        try {
            return employeeDAO.getEmployeesByDepartment(department.trim());
        } catch (SQLException e) {
            System.out.println("Database Error while filtering by department: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    public Employee getHighestPaidEmployee() {
        try {
            return employeeDAO.getHighestPaidEmployee();
        } catch (SQLException e) {
            System.out.println("Database Error while finding highest paid employee: " + e.getMessage());
            return null;
        }
    }

    public double getAverageSalary() {
        try {
            return employeeDAO.getAverageSalary();
        } catch (SQLException e) {
            System.out.println("Database Error while calculating average salary: " + e.getMessage());
            return 0.0;
        }
    }
}
