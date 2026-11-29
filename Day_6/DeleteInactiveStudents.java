package Day_6;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteInactiveStudents {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USER = "root";
    private static final String PASSWORD = "Snehithudu@143";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            
            // 1. Create a student table (dropping if exists so you can re-run cleanly)
            createStudentTable(conn);

            // 2. Insert at least 10 student records
            insertSampleStudents(conn);

            // 3. Display all students
            System.out.println("=== Initial Student Records ===");
            displayAllStudents(conn);

            // 4. Accept student ID from the user
            System.out.print("\nEnter the Student ID to delete: ");
            int studentIdToDelete = scanner.nextInt();

            // 5. Delete the corresponding student record using PreparedStatement & executeUpdate()
            String deleteSQL = "DELETE FROM students WHERE student_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(deleteSQL)) {
                pstmt.setInt(1, studentIdToDelete);
                int rowsAffected = pstmt.executeUpdate();

                // 7. Display a message if no record was deleted (or confirm deletion)
                if (rowsAffected > 0) {
                    System.out.println("\nSuccess: Student record with ID " + studentIdToDelete + " has been deleted.");
                } else {
                    System.out.println("\nNotice: No student record found with ID " + studentIdToDelete + ". No record was deleted.");
                }
            }

            // 6. Display the remaining students
            System.out.println("\n=== Remaining Student Records ===");
            displayAllStudents(conn);

        } catch (SQLException e) {
            System.err.println("Database error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }

    private static void createStudentTable(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate("DROP TABLE IF EXISTS students");
            String createTableSQL = "CREATE TABLE students ("
                    + "student_id INT PRIMARY KEY, "
                    + "name VARCHAR(100) NOT NULL, "
                    + "department VARCHAR(50), "
                    + "status VARCHAR(20)"
                    + ")";
            stmt.executeUpdate(createTableSQL);
        }
    }

    private static void insertSampleStudents(Connection conn) throws SQLException {
        String insertSQL = "INSERT INTO students (student_id, name, department, status) VALUES (?, ?, ?, ?)";
        Object[][] sampleData = {
            {101, "Aarav Sharma", "CSE", "Active"},
            {102, "Priya Patel", "ECE", "Discontinued"},
            {103, "Rohan Verma", "IT", "Active"},
            {104, "Sneha Reddy", "EEE", "Active"},
            {105, "Vikram Singh", "MECH", "Discontinued"},
            {106, "Ananya Iyer", "CSE", "Active"},
            {107, "Karthik Nair", "CIVIL", "Active"},
            {108, "Meera Joshi", "IT", "Discontinued"},
            {109, "Rahul Das", "ECE", "Active"},
            {110, "Divya Menon", "CSE", "Active"}
        };

        try (PreparedStatement pstmt = conn.prepareStatement(insertSQL)) {
            for (Object[] student : sampleData) {
                pstmt.setInt(1, (int) student[0]);
                pstmt.setString(2, (String) student[1]);
                pstmt.setString(3, (String) student[2]);
                pstmt.setString(4, (String) student[3]);
                pstmt.addBatch();
            }
            pstmt.executeBatch();
        }
    }

    private static void displayAllStudents(Connection conn) throws SQLException {
        String selectSQL = "SELECT * FROM students";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(selectSQL)) {

            System.out.printf("%-10s %-20s %-12s %-15s%n", "ID", "Name", "Department", "Status");
            System.out.println("------------------------------------------------------------");
            while (rs.next()) {
                int id = rs.getInt("student_id");
                String name = rs.getString("name");
                String dept = rs.getString("department");
                String status = rs.getString("status");
                System.out.printf("%-10d %-20s %-12s %-15s%n", id, name, dept, status);
            }
        }
    }
}
