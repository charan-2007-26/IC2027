package Day_7.Employee_Salary_Management;

public class Employee {
    private int employee_id;
    private String employee_name;
    private String designation;
    private double salary;
    private String department;
    //Parameterized constructors
    
    public Employee(int employee_id, String employee_name, String designation, double salary, String department) {
        this.employee_id = employee_id;
        this.employee_name = employee_name;
        this.designation = designation;
        this.salary = salary;
        this.department = department;
    }
    public Employee(int employee_id) {
        this.employee_id = employee_id;
    }
    //getters and setters
    public int getEmployee_id() {
        return employee_id;
    }
    public void setEmployee_id(int employee_id) {
        this.employee_id = employee_id;
    }
    public String getEmployee_name() {
        return employee_name;
    }
    public void setEmployee_name(String employee_name) {
        this.employee_name = employee_name;
    }
    public String getDesignation() {
        return designation;
    }
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
     @Override
    public String toString() {
        return "ID: " + employee_id + " | Name: " + employee_name + " | Designation :" +designation  +
               " | Salary: " + salary+" | Dept: " + department ;
    }
}
