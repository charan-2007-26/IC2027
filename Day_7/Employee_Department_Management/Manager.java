package Day_7.Employee_Department_Management;

public class Manager extends Employee {
    public Manager(int empId, String empName, double salary, int deptId) {
        super(empId, empName, "Manager", salary, deptId);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.20;
    }
}
