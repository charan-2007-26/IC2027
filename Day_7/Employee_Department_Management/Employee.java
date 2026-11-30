package Day_7.Employee_Department_Management;

public class Employee {
    private int empId;
    private String empName;
    private String role;
    private double salary;
    private int deptId;

    public Employee(int empId, String empName, String role, double salary, int deptId) {
        this.empId = empId;
        this.empName = empName;
        this.role = role;
        this.salary = salary;
        this.deptId = deptId;
    }

    public double calculateBonus() {
        return salary * 0.05;
    }

    public int getEmpId() {
        return empId;
    }

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }
}
