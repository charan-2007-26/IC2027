package W1Set2QP.Section_C;
class Employee{
    int employeeId;
    String employeeName;
    double salary;
    Employee(int employeeId,String employeeName,double salary){
        this.employeeId=employeeId;
        this.employeeName=employeeName;
        this.salary=salary;
    }

   void calculateSalary(){
    System.out.println(salary);
    }

}class Developer extends Employee{
    double bonus;
    Developer(int employeeId,String employeeName,double salary,double bonus){
        this.bonus=bonus;
    
        super(employeeId, employeeName, salary);
    }
    

     void  calculateSalary(){
        System.out.println(salary+(salary*bonus));
    }

}

public class Question2 {
    public static void main(String[] args) {
        Developer emp=new Developer(101, "Charan", 100000.00,0.10);
        emp.calculateSalary();
    }
    
}
