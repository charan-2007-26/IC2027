package W1Set1QP.Section_D.Student_Management_System;

import java.sql.*;
import java.util.Scanner;
class DbConnection{
   static  String url="jdbc:mysql://localhost:3306/college";
   static String username="root";
   static String password="Snehithudu@143";
    // establish connection
     Connection DbConn() throws Exception{
     return DriverManager.getConnection(url,username,password);
    
     }
   void AddStudent(int id,String name,int age,String department,String email) throws Exception{
    String sql="insert into students values(?,?,?,?,?);";
    PreparedStatement ps=DbConn().prepareStatement(sql);
    ps.setInt(1, id);
    ps.setString(2, name);
    ps.setInt(3, age);
    ps.setString(4, department);
    ps.setString(5, email);
    ps.executeUpdate();
    System.out.println("New Student Added Successfully ");
  }
  void DisplayStudent() throws Exception{
    String sql="select * from students";
    PreparedStatement ps=DbConn().prepareStatement(sql);
    ResultSet rs=ps.executeQuery();
    while (rs.next()) {
        System.out.print("Student Id : "+rs.getInt("Student_id")+
    "\n Student name : "+rs.getString("Student_name")+
"\n age :"+rs.getInt("age")+"\n department : "+rs.getString("department")+
"\n email : "+rs.getString("email"));
System.out.println();
        
    }
  }
//update student age using student id
  void UpdateStudent(int age,int id) throws Exception{
    String sql="update students set age=? where Student_id=?";
    PreparedStatement ps=DbConn().prepareStatement(sql);
    ps.setInt(1, age);
    ps.setInt(2, id);
    ps.executeUpdate();
    System.out.println("Updated Successfully ");

  }


//Delete student using student id
  void DeleteStudent(int id) throws Exception{
    String sql="delete from students where Student_id=?";
    PreparedStatement ps=DbConn().prepareStatement(sql);
    ps.setInt(1, id);
    ps.executeUpdate();
    System.out.println("Deleted Successfully ");

  }
}


public class Main {
    public static void main(String[] args) {
        DbConnection db=new DbConnection();
        Scanner sc=new Scanner(System.in);
        boolean condition=true;
        while (condition) {
            System.out.println("--Student Management System-- ");
        System.out.println("1.Add new Student");
        System.out.println("2.Display All Students");
        System.out.println("3.Update student marks with ID:");
        System.out.println("4.Delete student records with Student_id");
        System.out.println("5.Exit");
        System.out.println("Enter your choice:");
        int ch=sc.nextInt();
        switch (ch) {
            case 1:
                 System.out.println("Enter student id : ");
                 int id=sc.nextInt();
                 System.out.println("Enter student name : ");
                 String name=sc.next();
                 System.out.println("Enter student age: ");
                 int age=sc.nextInt();
                 System.out.println("Enter department: ");
                 String department=sc.next();
                 System.out.println("Enter student email : ");
                 String email=sc.next();
                 try {
                    db.AddStudent(id, name, age, department, email);
                 } catch (Exception e) {
                    System.out.println(e);
                   
                 }   
                break;
            case 2:
                try {
                    db.DisplayStudent();
                } catch (Exception e) {
                   System.out.println(e);
                }
                break;
            case 3:
                System.out.println("enter age to update: ");
                int uage=sc.nextInt();
                System.out.println("Enter student id to update the age :");
                int St_id=sc.nextInt();
                try {
                    db.UpdateStudent(uage, St_id);
                } catch (Exception e) {
                    System.out.println(e);
                }
                break;
            case 4:
                System.out.println("Enter student id to delete student records :");
                int stid=sc.nextInt();
                try {
                    db.DeleteStudent(stid);
                } catch (Exception e) {
                    System.out.println(e);
                }
                
                break;
            case 5:
                System.out.println("Exiting>>>>>>>>>>>");
                condition=false;
                
                break;
            
            default:
                break;
        }

    }
            
        }
    
}
