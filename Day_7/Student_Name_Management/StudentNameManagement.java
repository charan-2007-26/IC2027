package Day_7.Student_Name_Management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class StudentNameManagement {
    private static final String URL = setting("STUDENT_NAME_DB_URL", "jdbc:mysql://localhost:3306/college_db");
    private static final String USER = setting("STUDENT_NAME_DB_USER", "root");
    private static final String PASSWORD = setting("STUDENT_NAME_DB_PASSWORD", "");

    public static void main(String[] args) {
        try {
            initializeSchema();
            manageStudentNames();
        } catch (SQLException e) {
            System.err.println("Student name operation failed: " + e.getMessage());
        }
    }

    private static void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS student_name_records (" +
                "student_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "student_name VARCHAR(120) NOT NULL, " +
                "department VARCHAR(100) NOT NULL)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    private static void manageStudentNames() throws SQLException {
        Set<String> studentNames = new LinkedHashSet<>();
        String selectSql = "SELECT student_name FROM student_name_records ORDER BY student_id ASC";
        String insertSql = "INSERT INTO student_name_records (student_name, department) VALUES (?, ?)";

        try (Connection connection = getConnection();
             Scanner scanner = new Scanner(System.in)) {
            try (PreparedStatement selectStatement = connection.prepareStatement(selectSql);
                 ResultSet results = selectStatement.executeQuery()) {
                loadStudentNames(results, studentNames);
            }
            displayNames(studentNames);

            String searchName = readNonEmptyString(scanner, "Enter student name to search: ");
            System.out.println("Exists: " + studentNames.contains(searchName));

            String newName = readNonEmptyString(scanner, "Enter new student name to add: ");
            String department = readNonEmptyString(scanner, "Enter department: ");
            if (studentNames.contains(newName)) {
                System.out.println("Student name already exists: " + newName);
            } else {
                insertStudent(connection, insertSql, newName, department);
                studentNames.add(newName);
                System.out.println("Added student name: " + newName);
            }

            String removeName = readNonEmptyString(scanner, "Enter student name to remove from set: ");
            boolean removed = studentNames.remove(removeName);
            System.out.println(removed ? "Removed: " + removeName : "Not found: " + removeName);

            displayNames(studentNames);
            System.out.println("Unique student count: " + studentNames.size());
        }
    }

    private static void loadStudentNames(ResultSet results, Set<String> studentNames) throws SQLException {
        while (results.next()) {
            String name = results.getString("student_name");
            if (name != null && !name.trim().isEmpty()) {
                studentNames.add(name.trim());
            }
        }
    }

    private static void insertStudent(Connection connection, String sql, String name, String department)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setString(2, department);
            statement.executeUpdate();
        }
    }

    private static void displayNames(Set<String> studentNames) {
        System.out.println("Student Names:");
        if (studentNames.isEmpty()) {
            System.out.println("(none)");
            return;
        }
        for (String name : studentNames) {
            System.out.println("- " + name);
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

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }
}
