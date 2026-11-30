package Day_7.Hospital_Patient_Management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PatientDAO {

    public boolean registerPatient(Patient patient) {
        String sql = "INSERT INTO patients (patientName, age, disease, doctorName, consultationFee) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, patient.getName());
            ps.setInt(2, patient.getAge());
            ps.setString(3, patient.getDisease());
            ps.setString(4, patient.getDoctorName());
            ps.setDouble(5, patient.getConsultationFee());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Patient> getAllPatients() {
        List<Patient> list = new ArrayList<>();
        String sql = "SELECT patientId, patientName, age, disease, doctorName, consultationFee FROM patients";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Patient p = new Patient(
                        rs.getInt("patientId"),
                        rs.getString("patientName"),
                        rs.getInt("age"),
                        rs.getString("disease"),
                        rs.getString("doctorName"),
                        rs.getDouble("consultationFee")
                );
                list.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Patient getPatientById(int patientId) {
        String sql = "SELECT patientId, patientName, age, disease, doctorName, consultationFee FROM patients WHERE patientId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Patient(
                            rs.getInt("patientId"),
                            rs.getString("patientName"),
                            rs.getInt("age"),
                            rs.getString("disease"),
                            rs.getString("doctorName"),
                            rs.getDouble("consultationFee")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateDoctorAssignment(int patientId, String newDoctorName, double newConsultationFee) {
        String sql = "UPDATE patients SET doctorName = ?, consultationFee = ? WHERE patientId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newDoctorName);
            ps.setDouble(2, newConsultationFee);
            ps.setInt(3, patientId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deletePatient(int patientId) {
        String sql = "DELETE FROM patients WHERE patientId = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, patientId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}