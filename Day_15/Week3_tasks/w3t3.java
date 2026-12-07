package Week3_tasks;
class Student{
    int Student_ID;
    String name;
    String department;
    double a,b,c;
    public Student(int student_ID, String name, String department, double a, double b, double c) {
        Student_ID = student_ID;
        this.name = name;
        this.department = department;
        this.a = a;
        this.b = b;
        this.c = c;
    }
    void result(){
        System.out.println(Student_ID+" "+name+" "+department);
        double total=a+b+c;
        double percentage=(total/300)*100;
        if (a>35 && b>35 && c>35) {
            System.err.println("Pass");
            System.out.println("Total marks : "+total+" percentage : "+percentage);
        }else{
            System.out.println("fail");
            System.out.println("Total marks : "+total+" percentage : "+percentage);
        }   
        
    }
}

public class w3t3 {
    public static void main(String[] args) {
        Student stud1=new Student(1, "charan", "csd", 80, 90, 100);
        stud1.result();
         Student stud2=new Student(2, "Dhanush", "cse", 80, 90, 50);
        stud2.result();
    }
}
