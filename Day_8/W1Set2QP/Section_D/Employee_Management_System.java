package W1Set2QP.Section_D;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

class DAO {
    String url="jdbc:mysql://localhost:3306/day_5_tasks";
    String username="root";
    String password="Snehithudu@143";
    //establish connection
    Connection DBCon() throws Exception{
        return DriverManager.getConnection(url, username, password);
    }

    //Insert new Employee into database
    void AddEmployee(int id,String name,String desgnation,double salary,String department) throws Exception{
        String sql="insert into employees values(?,?,?,?,?);";
        PreparedStatement ps=DBCon().prepareStatement(sql);
        ps.setInt(1,id);
        ps.setString(2, name);
        ps.setString(3, desgnation);
        ps.setDouble(4, salary);
        ps.setString(5, department);
        
        ps.executeUpdate();
        System.out.println("Added Successfully");

    }
}




public class Employee_Management_System {
    public static void main(String[] args) {
        DAO dao=new DAO();
        Scanner sc=new Scanner(System.in);
        System.out.println("--Employee management system--");
        System.out.println("1.Register new Employee:");
        System.out.println("2.Display All employees:");
        System.out.println("3.Update Salary of an employee:");
        System.out.println("4.Delete an Employee:");
        System.out.println("5.Exit>>>");
        System.out.println("Enter your Choice:");
        int ch=sc.nextInt();
        switch (ch) {
            case 1:
                try {
                    dao.AddEmployee(110, "Amenn", "SDE", 180000.00, "development");
                
                } catch (Exception e) {
                    
                }
                break;
            case 2:
                
                break;
            case 3:
                
                break;
            case 4:
                
                break;
            case 5:
                
                break;                
        
            default:
                break;
        }

        
    }
    
}
