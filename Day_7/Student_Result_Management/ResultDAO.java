package Day_7.Student_Result_Management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ResultDAO implements ResultOperations {
    public void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS exam_results (" +
                "resultId INT PRIMARY KEY AUTO_INCREMENT, " +
                "studentId INT NOT NULL, " +
                "studentName VARCHAR(100) NOT NULL, " +
                "subject VARCHAR(100) NOT NULL, " +
                "marks INT NOT NULL CHECK (marks BETWEEN 0 AND 100), " +
                "result VARCHAR(30) NOT NULL)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    @Override
    public void insertResult(StudentResult result) throws SQLException {
        validateMarks(result.getMarks());
        String sql = "INSERT INTO exam_results (studentId, studentName, subject, marks, result) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, result.getStudentId());
            statement.setString(2, result.getStudentName());
            statement.setString(3, result.getSubject());
            statement.setInt(4, result.getMarks());
            statement.setString(5, result.getResult());
            statement.executeUpdate();
        }
    }

    @Override
    public List<StudentResult> getResultsByStudentId(int studentId) throws SQLException {
        List<StudentResult> results = new ArrayList<>();
        String sql = "SELECT resultId, studentId, studentName, subject, marks, result " +
                "FROM exam_results WHERE studentId = ? ORDER BY resultId";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    results.add(mapRow(resultSet));
                }
            }
        }
        return results;
    }

    @Override
    public void updateMarks(int resultId, int newMarks, String newResult) throws SQLException {
        validateMarks(newMarks);
        String sql = "UPDATE exam_results SET marks = ?, result = ? WHERE resultId = ?";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, newMarks);
            statement.setString(2, newResult);
            statement.setInt(3, resultId);
            int rows = statement.executeUpdate();
            System.out.println(rows + " row(s) updated.");
        }
    }

    @Override
    public List<StudentResult> getStudentsAbove80() throws SQLException {
        List<StudentResult> results = new ArrayList<>();
        String sql = "SELECT resultId, studentId, studentName, subject, marks, result " +
                "FROM exam_results WHERE marks > 80 ORDER BY marks DESC, resultId";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            while (resultSet.next()) {
                results.add(mapRow(resultSet));
            }
        }
        return results;
    }

    @Override
    public double getAverageMarks() throws SQLException {
        String sql = "SELECT AVG(marks) AS avg_marks FROM exam_results";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            return resultSet.getDouble("avg_marks");
        }
    }

    @Override
    public int getHighestMarks() throws SQLException {
        String sql = "SELECT MAX(marks) AS max_marks FROM exam_results";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {
            resultSet.next();
            return resultSet.getInt("max_marks");
        }
    }

    private StudentResult mapRow(ResultSet resultSet) throws SQLException {
        return new StudentResult(
                resultSet.getInt("resultId"),
                resultSet.getInt("studentId"),
                resultSet.getString("studentName"),
                resultSet.getString("subject"),
                resultSet.getInt("marks"),
                resultSet.getString("result"));
    }

    private void validateMarks(int marks) {
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
    }
}
