package Week3_tasks;
class Employee{
    int Employee_ID;
    String name;
    double basic_salary;
    String department;
    public Employee(int employee_ID, String name, double basic_salary, String department) {
        Employee_ID = employee_ID;
        this.name = name;
        this.basic_salary = basic_salary;
        this.department = department;
    }
    void SalaryReport(){
        System.out.println("---Employee Salary Report---");
        System.out.println("Employee ID : "+Employee_ID);
        System.out.println("Employee Name : "+name);
        System.out.println("Employee Department : "+department);
        double HRA=(basic_salary*18)/100;
        double DA=(basic_salary*20)/100;
        double netSalary=basic_salary+HRA+DA;
        System.out.println("Base Salary : "+basic_salary);
        System.out.println("HRA : "+HRA);
        System.out.println("DA : "+DA);
        System.out.println("Total Salary : "+netSalary);
    }
    
}

public class w3t4 {
    public static void main(String[] args) {
        Employee emp=new Employee(1, "charan", 10000, "CSE");
        emp.SalaryReport();
        Employee emp1=new Employee(1, "charan", 10000, "CSE");
        emp1.SalaryReport();
    }
    
}
