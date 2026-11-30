package W1Set1QP.Section_C;
class Student{
    private int Student_id;
    private String studentName;
    private int marks;
    //parameterized constructor
    public Student(int student_id, String studentName, int marks) {
        Student_id = student_id;
        this.studentName = studentName;
        this.marks = marks;
    }
    //getters and setters
    public int getStudent_id() {
        return Student_id;
    }
    public void setStudent_id(int student_id) {
        Student_id = student_id;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public int getMarks() {
        return marks;
    }
    public void setMarks(int marks) {
        this.marks = marks;
    }
    void displayDetails(){
        System.out.println("Student_id : "+getStudent_id());
        System.out.println("Student_name : "+getStudentName());               
        System.out.println("Marks : "+getMarks());
    }
}

public class Question_1 {
    public static void main(String[] args) {
        Student stud=new Student(101, "Charan", 99);
        stud.displayDetails();
    }
    
}
