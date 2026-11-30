package dao;

import model.Student;
import model.StudentMarks;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void initializeSchema() throws SQLException {
        String createStudents = "CREATE TABLE IF NOT EXISTS students (" +
                "student_id INT PRIMARY KEY, " +
                "student_name VARCHAR(120) NOT NULL, " +
                "department VARCHAR(100) NOT NULL, " +
                "age INT NOT NULL)";
        String createMarks = "CREATE TABLE IF NOT EXISTS marks (" +
                "mark_id INT PRIMARY KEY AUTO_INCREMENT, " +
                "student_id INT NOT NULL, " +
                "subject VARCHAR(100) NOT NULL, " +
                "marks INT NOT NULL CHECK (marks BETWEEN 0 AND 100), " +
                "UNIQUE KEY unique_student_subject (student_id, subject), " +
                "FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement students = connection.prepareStatement(createStudents);
             PreparedStatement marks = connection.prepareStatement(createMarks)) {
            students.executeUpdate();
            marks.executeUpdate();
        }
    }

    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT student_id, student_name, department, age FROM students ORDER BY student_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                students.add(new Student(
                        results.getInt("student_id"),
                        results.getString("student_name"),
                        results.getString("department"),
                        results.getInt("age")));
            }
        }
        return students;
    }

    public List<StudentMarks> getAllMarks() throws SQLException {
        List<StudentMarks> marksList = new ArrayList<>();
        String sql = "SELECT mark_id, student_id, subject, marks FROM marks ORDER BY mark_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                marksList.add(new StudentMarks(
                        results.getInt("mark_id"),
                        results.getInt("student_id"),
                        results.getString("subject"),
                        results.getInt("marks")));
            }
        }
        return marksList;
    }

    public boolean updateMarks(int studentId, String subject, int newMarks) throws SQLException {
        if (newMarks < 0 || newMarks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        String sql = "UPDATE marks SET marks = ? WHERE student_id = ? AND subject = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, newMarks);
            statement.setInt(2, studentId);
            statement.setString(3, subject);
            if (statement.executeUpdate() > 0) {
                return true;
            }
        }

        String existenceSql = "SELECT 1 FROM marks WHERE student_id = ? AND subject = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(existenceSql)) {
            statement.setInt(1, studentId);
            statement.setString(2, subject);
            try (ResultSet results = statement.executeQuery()) {
                return results.next();
            }
        }
    }

    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            return statement.executeUpdate() > 0;
        }
    }
}
