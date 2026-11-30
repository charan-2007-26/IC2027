package Day_7.Employee_Department_Management;

public class Developer extends Employee {
    public Developer(int empId, String empName, double salary, int deptId) {
        super(empId, empName, "Developer", salary, deptId);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.15;
    }
}
