package Day_6;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalPatientRegistration {

    private static final String URL = "jdbc:mysql://localhost:3306/day_5_tasks";
    private static final String USER = "root";
    private static final String PASSWORD = "Snehithudu@143";

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void registerPatient(Scanner scanner) {
        String sql = "INSERT INTO patients (patient_id, patient_name, age, disease, doctor_name) VALUES (?, ?, ?, ?, ?)";
        try {
            System.out.print("Enter Patient ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Patient Name: ");
            String name = scanner.nextLine().trim();

            System.out.print("Enter Age: ");
            int age = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Disease: ");
            String disease = scanner.nextLine().trim();

            System.out.print("Enter Assigned Doctor Name: ");
            String doctor = scanner.nextLine().trim();

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setInt(1, id);
                pstmt.setString(2, name);
                pstmt.setInt(3, age);
                pstmt.setString(4, disease);
                pstmt.setString(5, doctor);

                int rows = pstmt.executeUpdate();
                System.out.println(rows > 0 ? "Patient registered successfully." : "Registration failed.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid numeric input for ID or age.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    private static void printPatients(ResultSet rs) throws SQLException {
        boolean found = false;
        System.out.printf("%-12s %-25s %-6s %-25s %-25s%n",
                "Patient ID", "Patient Name", "Age", "Disease", "Doctor Name");
        System.out.println("-----------------------------------------------------------------------------------------------");
        while (rs.next()) {
            found = true;
            System.out.printf("%-12d %-25s %-6d %-25s %-25s%n",
                    rs.getInt("patient_id"),
                    rs.getString("patient_name"),
                    rs.getInt("age"),
                    rs.getString("disease"),
                    rs.getString("doctor_name"));
        }
        if (!found) {
            System.out.println("No matching patient records found.");
        }
    }

    public static void displayAllPatients() {
        String sql = "SELECT patient_id, patient_name, age, disease, doctor_name FROM patients ORDER BY patient_id";
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {

            printPatients(rs);
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void searchByPatientId(Scanner scanner) {
        String sql = "SELECT patient_id, patient_name, age, disease, doctor_name FROM patients WHERE patient_id = ?";
        try {
            System.out.print("Enter Patient ID to search: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setInt(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                    printPatients(rs);
                }
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid Patient ID.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void searchByDisease(Scanner scanner) {
        String sql = "SELECT patient_id, patient_name, age, disease, doctor_name FROM patients WHERE LOWER(disease) LIKE LOWER(?)";
        try {
            System.out.print("Enter Disease name to search: ");
            String disease = scanner.nextLine().trim();

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, "%" + disease + "%");
                try (ResultSet rs = pstmt.executeQuery()) {
                    printPatients(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void updateAssignedDoctor(Scanner scanner) {
        String sql = "UPDATE patients SET doctor_name = ? WHERE patient_id = ?";
        try {
            System.out.print("Enter Patient ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter New Assigned Doctor Name: ");
            String newDoctor = scanner.nextLine().trim();

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, newDoctor);
                pstmt.setInt(2, id);

                int rows = pstmt.executeUpdate();
                System.out.println(rows > 0
                        ? "Assigned doctor updated successfully."
                        : "No patient found with ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid Patient ID.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void deletePatient(Scanner scanner) {
        String sql = "DELETE FROM patients WHERE patient_id = ?";
        try {
            System.out.print("Enter Patient ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setInt(1, id);

                int rows = pstmt.executeUpdate();
                System.out.println(rows > 0
                        ? "Patient record deleted successfully."
                        : "No patient found with ID " + id);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid Patient ID.");
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void displayPatientsByDoctor(Scanner scanner) {
        String sql = "SELECT patient_id, patient_name, age, disease, doctor_name FROM patients WHERE LOWER(doctor_name) LIKE LOWER(?)";
        try {
            System.out.print("Enter Doctor Name: ");
            String doctor = scanner.nextLine().trim();

            try (Connection conn = getConnection();
                 PreparedStatement pstmt = conn.prepareStatement(sql)) {

                pstmt.setString(1, "%" + doctor + "%");
                try (ResultSet rs = pstmt.executeQuery()) {
                    printPatients(rs);
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\n=== Hospital Patient Registration Menu ===");
                System.out.println("1. Register new patient");
                System.out.println("2. Display all registered patients");
                System.out.println("3. Search patient using Patient ID");
                System.out.println("4. Search patients using Disease name");
                System.out.println("5. Update assigned doctor");
                System.out.println("6. Delete a patient record");
                System.out.println("7. Display patients assigned to a particular doctor");
                System.out.println("8. Exit");
                System.out.print("Choose an option: ");

                String choice = scanner.nextLine().trim();
                switch (choice) {
                    case "1":
                        registerPatient(scanner);
                        break;
                    case "2":
                        displayAllPatients();
                        break;
                    case "3":
                        searchByPatientId(scanner);
                        break;
                    case "4":
                        searchByDisease(scanner);
                        break;
                    case "5":
                        updateAssignedDoctor(scanner);
                        break;
                    case "6":
                        deletePatient(scanner);
                        break;
                    case "7":
                        displayPatientsByDoctor(scanner);
                        break;
                    case "8":
                        System.out.println("Exiting...");
                        return;
                    default:
                        System.out.println("Invalid option. Please enter 1-8.");
                }
            }
        }
    }
}
