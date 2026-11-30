package Day_7.Student_ArrayList_Management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

public class StudentManagementApp {
    private static final String URL = setting("STUDENT_ARRAY_DB_URL", "jdbc:mysql://localhost:3306/college_db");
    private static final String USER = setting("STUDENT_ARRAY_DB_USER", "root");
    private static final String PASSWORD = setting("STUDENT_ARRAY_DB_PASSWORD", "");

    private final List<Student> studentList = new ArrayList<>();

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS students (" +
                "student_id INT PRIMARY KEY, " +
                "student_name VARCHAR(100) NOT NULL, " +
                "department VARCHAR(100) NOT NULL, " +
                "age INT NOT NULL, " +
                "marks DECIMAL(5, 2) NOT NULL CHECK (marks BETWEEN 0 AND 100))";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    public void loadStudentsFromDB() throws SQLException {
        List<Student> loadedStudents = new ArrayList<>();
        String sql = "SELECT student_id, student_name, department, age, marks FROM students ORDER BY student_id";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                loadedStudents.add(new Student(
                        results.getInt("student_id"),
                        results.getString("student_name"),
                        results.getString("department"),
                        results.getInt("age"),
                        results.getDouble("marks")));
            }
        }
        studentList.clear();
        studentList.addAll(loadedStudents);
    }

    public void insertStudent(Student student) throws SQLException {
        validateStudent(student);
        String sql = "INSERT INTO students (student_id, student_name, department, age, marks) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, student.getStudentId());
            statement.setString(2, student.getStudentName());
            statement.setString(3, student.getDepartment());
            statement.setInt(4, student.getAge());
            statement.setDouble(5, student.getMarks());
            if (statement.executeUpdate() > 0) {
                studentList.add(student);
            }
        }
    }

    public void displayAllStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        studentList.forEach(System.out::println);
    }

    public Student searchById(int studentId) {
        for (Student student : studentList) {
            if (student.getStudentId() == studentId) {
                return student;
            }
        }
        return null;
    }

    public void displayByDepartment(String department) {
        boolean found = false;
        for (Student student : studentList) {
            if (student.getDepartment().equalsIgnoreCase(department)) {
                System.out.println(student);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students found in department " + department + ".");
        }
    }

    public boolean updateStudentMarks(int studentId, double newMarks) throws SQLException {
        validateMarks(newMarks);
        String sql = "UPDATE students SET marks = ? WHERE student_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setDouble(1, newMarks);
            statement.setInt(2, studentId);
            int rows = statement.executeUpdate();
            if (rows == 0 && !studentExists(connection, studentId)) {
                return false;
            }
        }

        for (Student student : studentList) {
            if (student.getStudentId() == studentId) {
                student.setMarks(newMarks);
                return true;
            }
        }
        loadStudentsFromDB();
        return true;
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            if (statement.executeUpdate() == 0) {
                return false;
            }
        }

        Iterator<Student> iterator = studentList.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getStudentId() == studentId) {
                iterator.remove();
                break;
            }
        }
        return true;
    }

    public int getTotalStudents() {
        return studentList.size();
    }

    private boolean studentExists(Connection connection, int studentId) throws SQLException {
        String sql = "SELECT 1 FROM students WHERE student_id = ?";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }

    private void validateStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null.");
        }
        if (student.getStudentId() <= 0) {
            throw new IllegalArgumentException("Student ID must be greater than zero.");
        }
        if (student.getStudentName() == null || student.getStudentName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (student.getDepartment() == null || student.getDepartment().trim().isEmpty()) {
            throw new IllegalArgumentException("Department cannot be empty.");
        }
        if (student.getAge() <= 0) {
            throw new IllegalArgumentException("Age must be greater than zero.");
        }
        validateMarks(student.getMarks());
    }

    private void validateMarks(double marks) {
        if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be a finite value between 0 and 100.");
        }
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }

    public static void main(String[] args) {
        StudentManagementApp app = new StudentManagementApp();
        try {
            app.initializeSchema();
            app.loadStudentsFromDB();
        } catch (SQLException e) {
            System.err.println("Could not initialize student records: " + e.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Enter your choice: ");
                try {
                    switch (choice) {
                        case 1 -> addStudent(scanner, app);
                        case 2 -> app.displayAllStudents();
                        case 3 -> searchStudent(scanner, app);
                        case 4 -> app.displayByDepartment(readNonEmptyString(scanner, "Department: "));
                        case 5 -> updateMarks(scanner, app);
                        case 6 -> deleteStudent(scanner, app);
                        case 7 -> System.out.println("Total students: " + app.getTotalStudents());
                        case 8 -> running = false;
                        default -> System.out.println("Invalid choice. Select an option from 1 to 8.");
                    }
                } catch (SQLException e) {
                    System.err.println("Database operation failed: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                System.out.println();
            }
        }
        System.out.println("Exiting Student Management.");
    }

    private static void printMenu() {
        System.out.println("===== STUDENT MANAGEMENT =====");
        System.out.println("1. Add student");
        System.out.println("2. Display all students");
        System.out.println("3. Search by ID");
        System.out.println("4. Display by department");
        System.out.println("5. Update marks");
        System.out.println("6. Delete student");
        System.out.println("7. Show total students");
        System.out.println("8. Exit");
    }

    private static void addStudent(Scanner scanner, StudentManagementApp app) throws SQLException {
        int id = readPositiveInt(scanner, "Student ID: ");
        String name = readNonEmptyString(scanner, "Student name: ");
        String department = readNonEmptyString(scanner, "Department: ");
        int age = readPositiveInt(scanner, "Age: ");
        double marks = readMarks(scanner);
        app.insertStudent(new Student(id, name, department, age, marks));
        System.out.println("Student added successfully.");
    }

    private static void searchStudent(Scanner scanner, StudentManagementApp app) {
        int id = readPositiveInt(scanner, "Student ID to search: ");
        Student student = app.searchById(id);
        System.out.println(student == null ? "Student not found." : student);
    }

    private static void updateMarks(Scanner scanner, StudentManagementApp app) throws SQLException {
        int id = readPositiveInt(scanner, "Student ID to update: ");
        double marks = readMarks(scanner);
        if (app.updateStudentMarks(id, marks)) {
            System.out.println("Marks updated successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static void deleteStudent(Scanner scanner, StudentManagementApp app) throws SQLException {
        int id = readPositiveInt(scanner, "Student ID to delete: ");
        if (app.deleteStudent(id)) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private static double readMarks(Scanner scanner) {
        while (true) {
            System.out.print("Marks (0-100): ");
            try {
                double marks = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(marks) && marks >= 0 && marks <= 100) {
                    return marks;
                }
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid mark from 0 to 100.");
                continue;
            }
            System.out.println("Marks must be between 0 and 100.");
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
