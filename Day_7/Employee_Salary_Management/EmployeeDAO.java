package Day_7.Employee_Salary_Management;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    public boolean addEmployee(Employee emp) throws SQLException {
        String sql = "INSERT INTO employees (employee_id, employee_name, designation, salary, department) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, emp.getEmployee_id());
            ps.setString(2, emp.getEmployee_name());
            ps.setString(3, emp.getDesignation());
            ps.setDouble(4, emp.getSalary());
            ps.setString(5, emp.getDepartment());

            return ps.executeUpdate() > 0;
        }
    }
    //search by Employee ID
    public Employee SearchByID(int id) throws SQLException {
        String sql = "Select * from employees where Employee_id=?";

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
 //Display all the employees
  public List<Employee> displayAllEmployees() throws SQLException{
    List<Employee> emp=new ArrayList<>();
    String sql="select * from employees";
    try(Connection con=DBConnection.getConnection();
         PreparedStatement ps=con.prepareStatement(sql);
         ResultSet rs=ps.executeQuery();){
            while(rs.next()) {
                emp.add(mapRowToStudent(rs));
            }    
         }
         return emp;
    }
    //update the salary by Employee Id
    public boolean UpdateEmpSalary(int id,double salary) throws SQLException {
        String sql = "update employees set salary=? where employee_id=?";

         try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, salary);
             ps.setInt(2, id);

                  return ps.executeUpdate()>0;
              
             }
    }

    
    
   // Helper method
    private Employee mapRowToStudent(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getInt("Employee_id"),
                rs.getString("Employee_name"),
                rs.getString("Designation"),
                rs.getDouble("salary"),
                rs.getString("department"));
    }


}
