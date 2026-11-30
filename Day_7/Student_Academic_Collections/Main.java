import dao.StudentDAO;
import model.Student;
import model.StudentMarks;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        try {
            dao.initializeSchema();

            ArrayList<Student> studentList = new ArrayList<>(dao.getAllStudents());
            List<StudentMarks> marksList = new ArrayList<>(dao.getAllMarks());

            HashSet<String> departments = new HashSet<>();
            HashMap<Integer, String> studentMap = new HashMap<>();
            TreeSet<Integer> uniqueSortedMarks = new TreeSet<>();

            for (Student student : studentList) {
                departments.add(student.getDepartment());
                studentMap.put(student.getStudentId(), student.getStudentName());
            }
            refreshMarksTree(marksList, uniqueSortedMarks);

            System.out.println("--- All Students (ArrayList) ---");
            if (studentList.isEmpty()) {
                System.out.println("No students found.");
            } else {
                studentList.forEach(System.out::println);
            }

            System.out.println("\n--- Search Student (HashMap) ---");
            int searchId = 101;
            System.out.println("ID " + searchId + " -> " +
                    studentMap.getOrDefault(searchId, "Not Found"));

            System.out.println("\n--- Unique Departments (HashSet) ---");
            if (departments.isEmpty()) {
                System.out.println("No departments found.");
            } else {
                departments.forEach(System.out::println);
            }

            System.out.println("\n--- Unique Sorted Marks Ascending (TreeSet) ---");
            if (uniqueSortedMarks.isEmpty()) {
                System.out.println("No marks found.");
            } else {
                uniqueSortedMarks.forEach(System.out::println);
            }

            System.out.println("\n--- Average Marks ---");
            System.out.printf("Average Marks: %.2f%n", calculateAverage(marksList));

            System.out.println("\n--- Students Scored Above 80 ---");
            displayAbove80(studentMap, marksList);

            System.out.println("\n--- Update Marks in DB & Collections ---");
            int updateStudentId = 101;
            String updateSubject = "Java";
            int updatedScore = 92;
            if (dao.updateMarks(updateStudentId, updateSubject, updatedScore)) {
                for (StudentMarks mark : marksList) {
                    if (mark.getStudentId() == updateStudentId
                            && mark.getSubject().equalsIgnoreCase(updateSubject)) {
                        mark.setMarks(updatedScore);
                    }
                }
                refreshMarksTree(marksList, uniqueSortedMarks);
                System.out.println("Updated marks for student " + updateStudentId + " in " + updateSubject);
            } else {
                System.out.println("No mark found for that student and subject.");
            }

            System.out.println("\n--- Delete Student in DB & Collections ---");
            int deleteStudentId = 103;
            if (dao.deleteStudent(deleteStudentId)) {
                studentList.removeIf(student -> student.getStudentId() == deleteStudentId);
                marksList.removeIf(mark -> mark.getStudentId() == deleteStudentId);
                studentMap.remove(deleteStudentId);
                refreshDepartments(studentList, departments);
                refreshMarksTree(marksList, uniqueSortedMarks);
                System.out.println("Deleted student ID " + deleteStudentId);
            } else {
                System.out.println("Student ID " + deleteStudentId + " not found.");
            }

            System.out.println("\n--- Complete Student Academic Report ---");
            generateAcademicReport(studentList, marksList);
        } catch (SQLException e) {
            System.err.println("Could not generate academic report: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static double calculateAverage(List<StudentMarks> marksList) {
        if (marksList.isEmpty()) {
            return 0.0;
        }
        long sum = 0;
        for (StudentMarks mark : marksList) {
            sum += mark.getMarks();
        }
        return (double) sum / marksList.size();
    }

    private static void displayAbove80(Map<Integer, String> studentMap, List<StudentMarks> marksList) {
        boolean found = false;
        for (StudentMarks mark : marksList) {
            if (mark.getMarks() > 80) {
                String name = studentMap.getOrDefault(mark.getStudentId(), "Unknown");
                System.out.println(name + " (ID: " + mark.getStudentId() + ") - " +
                        mark.getSubject() + ": " + mark.getMarks());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No marks above 80.");
        }
    }

    private static void refreshDepartments(List<Student> studentList, Set<String> departments) {
        departments.clear();
        for (Student student : studentList) {
            departments.add(student.getDepartment());
        }
    }

    private static void refreshMarksTree(List<StudentMarks> marksList, TreeSet<Integer> uniqueSortedMarks) {
        uniqueSortedMarks.clear();
        for (StudentMarks mark : marksList) {
            uniqueSortedMarks.add(mark.getMarks());
        }
    }

    private static void generateAcademicReport(List<Student> studentList, List<StudentMarks> marksList) {
        if (studentList.isEmpty()) {
            System.out.println("No student records available.");
            return;
        }
        for (Student student : studentList) {
            System.out.println("\nStudent: " + student.getStudentName() +
                    " | ID: " + student.getStudentId() + " | Dept: " + student.getDepartment());
            long total = 0;
            int count = 0;
            for (StudentMarks mark : marksList) {
                if (mark.getStudentId() == student.getStudentId()) {
                    System.out.println("  - " + mark.getSubject() + ": " + mark.getMarks());
                    total += mark.getMarks();
                    count++;
                }
            }
            if (count > 0) {
                System.out.printf("  Average: %.2f%n", (double) total / count);
            } else {
                System.out.println("  No marks recorded.");
            }
        }
    }
}
