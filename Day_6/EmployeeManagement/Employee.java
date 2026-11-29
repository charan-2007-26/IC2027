package Day_6.EmployeeManagement;

public class Employee {
    private int emp_id;
    private String emp_name;
    private String depatment;
    private double salary;
    //constructor
    
    public Employee(int emp_id, String emp_name, String depatment, double salary) {
        this.emp_id = emp_id;
        this.emp_name = emp_name;
        this.depatment = depatment;
        this.salary = salary;
    }
    //setters
    public void setEmp_id(int emp_id) {
        this.emp_id = emp_id;
    }
    public void setEmp_name(String emp_name) {
        this.emp_name = emp_name;
    }
    public void setDepatment(String depatment) {
        this.depatment = depatment;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    //getter
    public int getEmp_id() {
        return emp_id;
    }
    public String getEmp_name() {
        return emp_name;
    }
    public String getDepatment() {
        return depatment;
    }
    public double getSalary() {
        return salary;
    }
    //tostring
    @Override
    public String toString() {
        return "Employee [emp_id=" + emp_id + ", emp_name=" + emp_name + ", depatment=" + depatment + ", salary="
                + salary + "]";
    }

    
}
