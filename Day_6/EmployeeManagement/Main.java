package Day_6.EmployeeManagement;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeService service = new EmployeeService();
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(scanner, "Enter Your Choice: ");

            switch (choice) {
                case 1 -> {
                    int id = readInt(scanner, "Enter Employee id: ");
                    String name = readNonEmptyString(scanner, "Enter Employee Name: ");
                    String dept = readNonEmptyString(scanner, "Enter Department: ");
                    double salary = readPositiveDouble(scanner, "Enter Salary: ");
                    System.out.println(service.addEmployee(id,name, dept, salary));
                }
                case 2 -> {
                    List<Employee> employees = service.getAllEmployees();
                    if (employees.isEmpty()) {
                        System.out.println("No employees found.");
                    } else {
                        employees.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    int id = readInt(scanner, "Enter Employee ID to Search: ");
                    Employee emp = service.searchEmployeeById(id);
                    System.out.println(emp != null ? emp : "Employee not found with ID " + id + ".");
                }
                case 4 -> {
                    int id = readInt(scanner, "Enter Employee ID to Update: ");
                    String name = readNonEmptyString(scanner, "Enter New Name: ");
                    String dept = readNonEmptyString(scanner, "Enter New Department: ");
                    System.out.println(service.updateEmployeeDetails(id, name, dept));
                }
                case 5 -> {
                    int id = readInt(scanner, "Enter Employee ID to Update Salary: ");
                    double salary = readPositiveDouble(scanner, "Enter New Salary: ");
                    System.out.println(service.updateEmployeeSalary(id, salary));
                }
                case 6 -> {
                    int id = readInt(scanner, "Enter Employee ID to Delete: ");
                    System.out.println(service.deleteEmployee(id));
                }
                case 7 -> {
                    String dept = readNonEmptyString(scanner, "Enter Department Name: ");
                    List<Employee> matches = service.getEmployeesByDepartment(dept);
                    if (matches.isEmpty()) {
                        System.out.println("No employees found in department: " + dept);
                    } else {
                        matches.forEach(System.out::println);
                    }
                }
                case 8 -> {
                    Employee topPaid = service.getHighestPaidEmployee();
                    System.out.println(topPaid != null ? topPaid : "No employee records available.");
                }
                case 9 -> {
                    double avgSalary = service.getAverageSalary();
                    System.out.printf("Average Salary: %.2f%n", avgSalary);
                }
                case 10 -> {
                    running = false;
                    System.out.println("Exiting Employee Management System. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please select an option from 1 to 10.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("========== EMPLOYEE MANAGEMENT SYSTEM ==========");
        System.out.println("1. Add Employee");
        System.out.println("2. View All Employees");
        System.out.println("3. Search Employee");
        System.out.println("4. Update Employee Details");
        System.out.println("5. Update Employee Salary");
        System.out.println("6. Delete Employee");
        System.out.println("7. Display Employees by Department");
        System.out.println("8. Display Highest Paid Employee");
        System.out.println("9. Display Average Salary");
        System.out.println("10. Exit");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static double readPositiveDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value > 0) {
                    return value;
                }
                System.out.println("Value must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input cannot be empty.");
        }
    }
}