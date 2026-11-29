package Day_7.Employee_Salary_Management;

import java.util.List;
import java.util.Scanner;

/*Create an Employee class with private fields.
Create constructors to initialize employee information.
Create getter and setter methods.
Create an EmployeeDAO class.
Insert employee details into MySQL.
Search an employee using employee ID.
Update employee salary.
Create overloaded updateSalary() methods:
Update salary using employee ID.
Update salary using employee ID and percentage increment.
Display updated employee details.
+---------------+-------------+------+-----+---------+-------+
| Field         | Type        | Null | Key | Default | Extra |
+---------------+-------------+------+-----+---------+-------+
| employee_id   | int         | YES  |     | NULL    |       |
| employee_name | varchar(50) | YES  |     | NULL    |       |
| designation   | varchar(50) | YES  |     | NULL    |       |
| salary        | double      | YES  |     | NULL    |       |
| department    | varchar(50) | YES  |     | NULL    |       |
+---------------+-------------+------+-----+---------+-------+ */

public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        EmployeeDAO Edao=new EmployeeDAO();
        System.out.println("Employee Salary Managements");
        boolean con=true;
        while (con) {
            System.out.println("1.Insert employee details into MySQL.");
            System.out.println("2.Search an employee using employee ID.");
            System.out.println("3.Display all employees:");
            System.out.println("4.Update salary using employee ID.");
            System.out.println("5.Exit");
            System.out.println("Enter your choice :");
            int ch=sc.nextInt();
            switch (ch) {
                case 1: 
                System.out.println("Fill the form to register");
                System.out.println("Enter employee id :");
                int emp_id=sc.nextInt();
                System.out.println("enter employee name :");
                String emp_name=sc.next();
                System.out.println("Enter designation: ");
                String designation=sc.next();
                System.out.println("Enter salary:");
                double salary=sc.nextDouble();
                System.out.println("Enter department: ");
                String department=sc.next();
                Employee empData=new Employee(emp_id, emp_name, designation, salary, department);
                try {
                    if (Edao.addEmployee(empData)) {
                    System.out.println("Employee added successfully!");
                }else{
                    System.out.println("Database Connection failed!!!!");
                }
                } catch (Exception e) {
                   
                }
                
                    break;
                case 2: 
                     System.out.println("Enter Employee_id :");
                     int id=sc.nextInt();  
                    try {
                        Employee found = Edao.SearchByID(id);
                        if (found != null) {
                            System.out.println(found);
                        } else {
                            System.out.println("Student not found.");
                        }
                    } catch (Exception e) {
                        
                    }

                    break;
                case 3: 
                   try {
                    List<Employee> employee=Edao.displayAllEmployees();
                if (employee.isEmpty()) {
                    System.out.println("Not Found");
                }else{
                    for (Employee i : employee) {
                        System.out.println(i);
                    }
                }
                   } catch (Exception e) {
                    // TODO: handle exception
                   }
                     
                    break; 
                case 4:
                    System.out.println("Enter Employee id:");
                    int Emp_id=sc.nextInt();
                    System.out.println("Enter salary to update :");
                    double sal=sc.nextDouble();
                    try {
                        boolean uEmployee=Edao.UpdateEmpSalary(Emp_id, sal);
                    if (uEmployee!=false) {
                        System.out.println("Salary updated Successfully!!!!!!!1");
                    }else{
                        System.out.println("Not updated!!!!!!");
                    }
                    } catch (Exception e) {
                        // TODO: handle exception
                    }

                    break;    
                case 5:
                    System.out.println("Exiting>>>>>>");
                    con=false;
                    break;      
            
                default:
                    break;
            }


            
        }

    }
}
