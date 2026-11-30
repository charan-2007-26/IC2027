package Day_7.Student_Result_Management;

import java.sql.SQLException;
import java.util.List;

public interface ResultOperations {
    void insertResult(StudentResult result) throws SQLException;

    List<StudentResult> getResultsByStudentId(int studentId) throws SQLException;

    void updateMarks(int resultId, int newMarks, String newResult) throws SQLException;

    List<StudentResult> getStudentsAbove80() throws SQLException;

    double getAverageMarks() throws SQLException;

    int getHighestMarks() throws SQLException;
}
