package Day_7.Employee_Department_Management;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws SQLException {
        EmployeeDAO dao = new EmployeeDAO();
        dao.initializeSchema();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Enter your choice: ");
                try {
                    switch (choice) {
                        case 1 -> addDepartment(scanner, dao);
                        case 2 -> addEmployee(scanner, dao);
                        case 3 -> dao.displayEmployeesDepartmentWise();
                        case 4 -> searchEmployee(scanner, dao);
                        case 5 -> dao.displayEmployeesWithDepartments();
                        case 6 -> dao.displayAllBonusesPolymorphic();
                        case 7 -> running = false;
                        default -> System.out.println("Invalid choice. Select an option from 1 to 7.");
                    }
                } catch (SQLException e) {
                    System.err.println("Database operation failed: " + e.getMessage());
                }
                System.out.println();
            }
        }
        System.out.println("Exiting Employee Department Management.");
    }

    private static void printMenu() {
        System.out.println("===== EMPLOYEE DEPARTMENT MANAGEMENT =====");
        System.out.println("1. Add department");
        System.out.println("2. Add employee");
        System.out.println("3. Display employees department-wise");
        System.out.println("4. Search employee by ID");
        System.out.println("5. Display employees with departments");
        System.out.println("6. Calculate employee bonuses");
        System.out.println("7. Exit");
    }

    private static void addDepartment(Scanner scanner, EmployeeDAO dao) throws SQLException {
        int id = readInt(scanner, "Department ID: ");
        String name = readNonEmptyString(scanner, "Department name: ");
        dao.insertDepartment(new Department(id, name));
        System.out.println("Department added.");
    }

    private static void addEmployee(Scanner scanner, EmployeeDAO dao) throws SQLException {
        String name = readNonEmptyString(scanner, "Employee name: ");
        String role = readRole(scanner);
        double salary = readSalary(scanner);
        int deptId = readInt(scanner, "Department ID: ");
        dao.insertEmployee(createEmployee(0, name, role, salary, deptId));
        System.out.println("Employee added.");
    }

    private static void searchEmployee(Scanner scanner, EmployeeDAO dao) throws SQLException {
        int id = readInt(scanner, "Employee ID: ");
        Employee employee = dao.searchEmployeeById(id);
        if (employee == null) {
            System.out.println("Employee not found.");
        } else {
            System.out.printf("ID: %d | Name: %s | Role: %s | Salary: %.2f | Department ID: %d%n",
                    employee.getEmpId(), employee.getEmpName(), employee.getRole(),
                    employee.getSalary(), employee.getDeptId());
        }
    }

    private static Employee createEmployee(int id, String name, String role, double salary, int deptId) {
        return switch (role.toLowerCase()) {
            case "developer" -> new Developer(id, name, salary, deptId);
            case "tester" -> new Tester(id, name, salary, deptId);
            case "manager" -> new Manager(id, name, salary, deptId);
            default -> new Employee(id, name, role, salary, deptId);
        };
    }

    private static String readRole(Scanner scanner) {
        String role = readNonEmptyString(scanner, "Role (Developer, Tester, Manager, or other): ");
        if (role.equalsIgnoreCase("developer")) {
            return "Developer";
        }
        if (role.equalsIgnoreCase("tester")) {
            return "Tester";
        }
        if (role.equalsIgnoreCase("manager")) {
            return "Manager";
        }
        return role;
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

    private static double readSalary(Scanner scanner) {
        while (true) {
            System.out.print("Salary: ");
            try {
                double salary = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(salary) && salary >= 0) {
                    return salary;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid non-negative salary.");
                continue;
            }
            System.out.println("Salary must be a finite non-negative number.");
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
