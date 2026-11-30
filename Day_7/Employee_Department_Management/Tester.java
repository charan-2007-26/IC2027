package Day_7.Employee_Department_Management;

public class Tester extends Employee {
    public Tester(int empId, String empName, double salary, int deptId) {
        super(empId, empName, "Tester", salary, deptId);
    }

    @Override
    public double calculateBonus() {
        return getSalary() * 0.10;
    }
}
