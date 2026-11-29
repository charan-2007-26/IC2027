package Day_6.EmployeeManagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
public class EmployeeDAO {

    private static final String TABLE_NAME = "employee"; 
    // Change to "employee" if your table is singular

    public boolean addEmployee(Employee emp) throws SQLException {
        String sql = "INSERT INTO"+" TABLE_NAME "+"(emp_id,emp_name, department, salary) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
            
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, emp.getEmp_id());
            ps.setString(2, emp.getEmp_name());
            ps.setString(3,emp.getDepatment());
            ps.setDouble(4, emp.getSalary()); 
            
            return ps.executeUpdate() > 0;
        }
    }
    
    public List<Employee> getAllEmployees() throws SQLException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRowToEmployee(rs));
            }
        }
        return list;
    }

    public Employee searchEmployeeById(int id) throws SQLException {
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRowToEmployee(rs);
                }
            }
        }
        return null;
    }

    public boolean updateEmployeeDetails(int id, String name, String department) throws SQLException {
        String sql = "UPDATE " + TABLE_NAME + " SET emp_name = ?, department = ? WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, department);
            ps.setInt(3, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateEmployeeSalary(int id, double salary) throws SQLException {
        String sql = "UPDATE " + TABLE_NAME + " SET salary = ? WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteEmployee(int id) throws SQLException {
        String sql = "DELETE FROM " + TABLE_NAME + " WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    public List<Employee> getEmployeesByDepartment(String department) throws SQLException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE_NAME + " WHERE department = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, department);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRowToEmployee(rs));
                }
            }
        }
        return list;
    }

    public Employee getHighestPaidEmployee() throws SQLException {
        String sql = "SELECT * FROM " + TABLE_NAME + " ORDER BY salary DESC LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return mapRowToEmployee(rs);
            }
        }
        return null;
    }

    public double getAverageSalary() throws SQLException {
        String sql = "SELECT AVG(salary) AS avg_sal FROM " + TABLE_NAME;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getDouble("avg_sal");
            }
        }
        return 0.0;
    }
    private Employee mapRowToEmployee(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getInt("emp_id"),
                rs.getString("emp_name"),
                rs.getString("department"),
                rs.getDouble("salary") );
    }


    
}