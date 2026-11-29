package Day_6;

import java.sql.*;
import java.util.Scanner;

public class StudentAttendanceManagement {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USER = "root";
    private static final String PASSWORD = "Snehithudu@143";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connected to database successfully!");

            while (true) {
                System.out.println("\n=== Student Attendance Management ===");
                System.out.println("1. Insert Attendance Details");
                System.out.println("2. Display All Attendance Records");
                System.out.println("3. Search Attendance by Student ID");
                System.out.println("4. Calculate & Update Attendance Percentage");
                System.out.println("5. Update Attendance After a New Class");
                System.out.println("6. Display Students with Attendance Below 75%");
                System.out.println("7. Display Students with Attendance Above 90%");
                System.out.println("8. Exit");
                System.out.print("Enter your choice: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> insertAttendance(con, sc);
                    case 2 -> displayAllRecords(con);
                    case 3 -> searchByStudentId(con, sc);
                    case 4 -> calculateAttendancePercentage(con, sc);
                    case 5 -> updateAfterNewClass(con, sc);
                    case 6 -> displayBelow75(con);
                    case 7 -> displayAbove90(con);
                    case 8 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid choice! Try again.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 1. Insert attendance details
    private static void insertAttendance(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Attendance ID: ");
        int attendanceId = sc.nextInt();
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();
        System.out.print("Enter Total Classes: ");
        int totalClasses = sc.nextInt();
        System.out.print("Enter Attended Classes: ");
        int attendedClasses = sc.nextInt();

        double percentage = (totalClasses > 0) ? ((double) attendedClasses / totalClasses) * 100 : 0.0;

        String sql = "INSERT INTO attendance (attendance_id, student_id, student_name, total_classes, attended_classes, attendance_percentage) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, attendanceId);
            pst.setInt(2, studentId);
            pst.setString(3, studentName);
            pst.setInt(4, totalClasses);
            pst.setInt(5, attendedClasses);
            pst.setDouble(6, percentage);

            int rows = pst.executeUpdate();
            System.out.println(rows + " record(s) inserted successfully.");
        }
    }

    // 2. Display all attendance records
    private static void displayAllRecords(Connection con) throws SQLException {
        String sql = "SELECT * FROM attendance";
        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            printResultSet(rs);
        }
    }

    // 3. Search attendance using student ID
    private static void searchByStudentId(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to search: ");
        int studentId = sc.nextInt();

        String sql = "SELECT * FROM attendance WHERE student_id = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, studentId);
            try (ResultSet rs = pst.executeQuery()) {
                printResultSet(rs);
            }
        }
    }

    // 4. Calculate attendance percentage
    private static void calculateAttendancePercentage(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID to calculate percentage: ");
        int studentId = sc.nextInt();

        String selectSql = "SELECT total_classes, attended_classes FROM attendance WHERE student_id = ?";
        try (PreparedStatement selectPst = con.prepareStatement(selectSql)) {
            selectPst.setInt(1, studentId);
            try (ResultSet rs = selectPst.executeQuery()) {
                if (rs.next()) {
                    int total = rs.getInt("total_classes");
                    int attended = rs.getInt("attended_classes");
                    double percentage = (total > 0) ? ((double) attended / total) * 100 : 0.0;

                    String updateSql = "UPDATE attendance SET attendance_percentage = ? WHERE student_id = ?";
                    try (PreparedStatement updatePst = con.prepareStatement(updateSql)) {
                        updatePst.setDouble(1, percentage);
                        updatePst.setInt(2, studentId);
                        updatePst.executeUpdate();
                        System.out.printf("Calculated Attendance Percentage: %.2f%%\n", percentage);
                    }
                } else {
                    System.out.println("Student ID not found.");
                }
            }
        }
    }

    // 5. Update attendance after a new class
    private static void updateAfterNewClass(Connection con, Scanner sc) throws SQLException {
        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();
        System.out.print("Did the student attend the class? (true/false): ");
        boolean isPresent = sc.nextBoolean();

        String selectSql = "SELECT total_classes, attended_classes FROM attendance WHERE student_id = ?";
        try (PreparedStatement selectPst = con.prepareStatement(selectSql)) {
            selectPst.setInt(1, studentId);
            try (ResultSet rs = selectPst.executeQuery()) {
                if (rs.next()) {
                    int total = rs.getInt("total_classes") + 1;
                    int attended = rs.getInt("attended_classes") + (isPresent ? 1 : 0);
                    double percentage = ((double) attended / total) * 100;

                    String updateSql = "UPDATE attendance SET total_classes = ?, attended_classes = ?, attendance_percentage = ? WHERE student_id = ?";
                    try (PreparedStatement updatePst = con.prepareStatement(updateSql)) {
                        updatePst.setInt(1, total);
                        updatePst.setInt(2, attended);
                        updatePst.setDouble(3, percentage);
                        updatePst.setInt(4, studentId);
                        updatePst.executeUpdate();
                        System.out.println("Attendance updated after new class!");
                    }
                } else {
                    System.out.println("Student ID not found.");
                }
            }
        }
    }

    // 6. Display students whose attendance is below 75%
    private static void displayBelow75(Connection con) throws SQLException {
        String sql = "SELECT * FROM attendance WHERE attendance_percentage < 75";
        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            System.out.println("\n--- Students with Attendance Below 75% ---");
            printResultSet(rs);
        }
    }

    // 7. Display students whose attendance is above 90%
    private static void displayAbove90(Connection con) throws SQLException {
        String sql = "SELECT * FROM attendance WHERE attendance_percentage > 90";
        try (PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            System.out.println("\n--- Students with Attendance Above 90% ---");
            printResultSet(rs);
        }
    }

    // Helper method to print ResultSet cleanly
    private static void printResultSet(ResultSet rs) throws SQLException {
        boolean found = false;
        while (rs.next()) {
            found = true;
            System.out.printf("Att_ID: %d | Stu_ID: %d | Name: %s | Total: %d | Attended: %d | Percentage: %.2f%%\n",
                    rs.getInt("attendance_id"),
                    rs.getInt("student_id"),
                    rs.getString("student_name"),
                    rs.getInt("total_classes"),
                    rs.getInt("attended_classes"),
                    rs.getDouble("attendance_percentage"));
        }
        if (!found) {
            System.out.println("No matching records found.");
        }
    }
}