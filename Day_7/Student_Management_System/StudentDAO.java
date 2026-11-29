package Day_7.Student_Management_System;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static final String TABLE = "students";

    // Create
    public boolean addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO " + TABLE + " (Student_id, Student_name, age, department, email) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, student.getStudent_id());
            ps.setString(2, student.getStudent_name());
            ps.setInt(3, student.getAge());
            ps.setString(4, student.getDepartment());
            ps.setString(5, student.getEmail());

            return ps.executeUpdate() > 0;
        }
    }

    // Read All
    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE;
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }
        }
        return students;
    }

    // Read by ID
    public Student getStudentById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE + " WHERE Student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToStudent(rs);
                }
            }
        }
        return null;
    }

    // Update
    public boolean updateStudent(Student student) throws SQLException {
        String sql = "UPDATE " + TABLE + " SET Student_name = ?, age = ?, department = ?, email = ? WHERE Student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, student.getStudent_name());
            ps.setInt(2, student.getAge());
            ps.setString(3, student.getDepartment());
            ps.setString(4, student.getEmail());
            ps.setInt(5, student.getStudent_id());

            return ps.executeUpdate() > 0;
        }
    }

    // Delete
    public boolean deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE + " WHERE Student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    // Helper method
    private Student mapRowToStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("Student_id"),
                rs.getString("Student_name"),
                rs.getInt("age"),
                rs.getString("department"),
                rs.getString("email"));
    }
}
