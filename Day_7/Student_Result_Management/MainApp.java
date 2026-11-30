package Day_7.Student_Result_Management;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        ResultDAO dao = new ResultDAO();
        try {
            dao.initializeSchema();
        } catch (SQLException e) {
            System.err.println("Could not initialize the results table: " + e.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Enter your choice: ");
                try {
                    switch (choice) {
                        case 1 -> insertResult(scanner, dao);
                        case 2 -> showResultsForStudent(scanner, dao);
                        case 3 -> updateMarks(scanner, dao);
                        case 4 -> printResults(dao.getStudentsAbove80());
                        case 5 -> System.out.printf("Average marks: %.2f%n", dao.getAverageMarks());
                        case 6 -> System.out.println("Highest marks: " + dao.getHighestMarks());
                        case 7 -> running = false;
                        default -> System.out.println("Invalid choice. Select an option from 1 to 7.");
                    }
                } catch (SQLException e) {
                    System.err.println("Database operation failed: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                System.out.println();
            }
        }
        System.out.println("Exiting Student Result Management.");
    }

    private static void printMenu() {
        System.out.println("===== STUDENT RESULT MANAGEMENT =====");
        System.out.println("1. Insert result");
        System.out.println("2. View results by student ID");
        System.out.println("3. Update marks and result");
        System.out.println("4. View students scoring above 80");
        System.out.println("5. Show average marks");
        System.out.println("6. Show highest marks");
        System.out.println("7. Exit");
    }

    private static void insertResult(Scanner scanner, ResultOperations dao) throws SQLException {
        int studentId = readInt(scanner, "Student ID: ");
        String studentName = readNonEmptyString(scanner, "Student name: ");
        String subject = readNonEmptyString(scanner, "Subject: ");
        int marks = readMarks(scanner, "Marks (0-100): ");
        String result = readNonEmptyString(scanner, "Result (for example, Pass or Fail): ");
        dao.insertResult(new StudentResult(studentId, studentName, subject, marks, result));
        System.out.println("Result inserted.");
    }

    private static void showResultsForStudent(Scanner scanner, ResultOperations dao) throws SQLException {
        int studentId = readInt(scanner, "Student ID: ");
        List<StudentResult> results = dao.getResultsByStudentId(studentId);
        if (results.isEmpty()) {
            System.out.println("No results found for student ID " + studentId + ".");
        } else {
            printResults(results);
        }
    }

    private static void updateMarks(Scanner scanner, ResultOperations dao) throws SQLException {
        int resultId = readInt(scanner, "Result ID to update: ");
        int marks = readMarks(scanner, "New marks (0-100): ");
        String result = readNonEmptyString(scanner, "New result (for example, Pass or Fail): ");
        dao.updateMarks(resultId, marks, result);
    }

    private static void printResults(List<StudentResult> results) {
        if (results.isEmpty()) {
            System.out.println("No results found.");
            return;
        }
        results.forEach(System.out::println);
    }

    private static int readMarks(Scanner scanner, String prompt) {
        while (true) {
            int marks = readInt(scanner, prompt);
            if (marks >= 0 && marks <= 100) {
                return marks;
            }
            System.out.println("Marks must be between 0 and 100.");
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
