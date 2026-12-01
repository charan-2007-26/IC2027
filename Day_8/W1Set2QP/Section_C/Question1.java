package W1Set2QP.Section_C;
class Employee{
    private int employeeId;
    private String employeeName;
    private double salary;
    //Constructor
    public Employee(int employeeId, String employeeName, double salary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }
    //getters and setters
    public int getEmployeeId() {
        return employeeId;
    }
    
    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
    public String getEmployeeName() {
        return employeeName;
    }
    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    //method to display details
    void displayDetails(){
        System.out.println("Employee id :"+getEmployeeId());
        System.out.println("Employee name :"+getEmployeeName());
        System.out.println("Salary :"+getSalary());
    }
    
}

public class Question1 {
    public static void main(String[] args) {
        Employee emp=new Employee(101, "Charan", 85000.00);
        emp.displayDetails();
        
    }
    
}
