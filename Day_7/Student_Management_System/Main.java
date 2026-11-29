package Day_7.Student_Management_System;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO stDAO = new StudentDAO();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int ch = scanner.nextInt();
            scanner.nextLine(); // Consume leftover newline

            try {
                switch (ch) {
                    case 1:
                        System.out.print("Enter Student ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Student Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter Department: ");
                        String dept = scanner.nextLine();
                        System.out.print("Enter Email: ");
                        String email = scanner.nextLine();

                        Student std = new Student(id, name, age, dept, email);
                        if (stDAO.addStudent(std)) {
                            System.out.println("Student added successfully!");
                        } else {
                            System.out.println("Failed to add student.");
                        }
                        break;

                    case 2:
                        List<Student> students = stDAO.getAllStudents();
                        if (students.isEmpty()) {
                            System.out.println("No students found.");
                        } else {
                            for (Student s : students) {
                                System.out.println(s);
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter Student ID to search: ");
                        int searchId = scanner.nextInt();
                        Student found = stDAO.getStudentById(searchId);
                        if (found != null) {
                            System.out.println(found);
                        } else {
                            System.out.println("Student not found.");
                        }
                        break;

                    case 4:
                        System.out.print("Enter Student ID to update: ");
                        int updateId = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter New Name: ");
                        String newName = scanner.nextLine();
                        System.out.print("Enter New Age: ");
                        int newAge = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter New Department: ");
                        String newDept = scanner.nextLine();
                        System.out.print("Enter New Email: ");
                        String newEmail = scanner.nextLine();

                        Student updatedStd = new Student(updateId, newName, newAge, newDept, newEmail);
                        if (stDAO.updateStudent(updatedStd)) {
                            System.out.println("Student updated successfully!");
                        } else {
                            System.out.println("Student ID not found.");
                        }
                        break;

                    case 5:
                        System.out.print("Enter Student ID to delete: ");
                        int deleteId = scanner.nextInt();
                        if (stDAO.deleteStudent(deleteId)) {
                            System.out.println("Student deleted successfully!");
                        } else {
                            System.out.println("Student ID not found.");
                        }
                        break;

                    case 6:
                        System.out.println("Exiting...");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }
}
