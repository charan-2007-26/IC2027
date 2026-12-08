import java.util.ArrayList;
import java.util.List;
class student{
    int studentID;
    String name;
    String department;
    int marks;
    public student(int studentID, String name, String department, int marks) {
        this.studentID = studentID;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }
    @Override
     public String toString() {
    return "StudentID : "+studentID+ " ||  Student Name : "+name+" || department : "+department+" || Marks : "+marks;
  }

    
}
public class task_5 {
    public static void main(String[] args) {
        List<student> studentManagement=new ArrayList<>();
        //add multiple student records
        studentManagement.add(new student(1, "charan", "CSE-DS", 80));
        studentManagement.add(new student(2, "Dhanush", "CSE-AI", 85));
        studentManagement.add(new student(3, "prasad", "CSE-DS", 86));
        studentManagement.add(new student(4, "nithin", "CSE", 90));
        studentManagement.add(new student(5, "Rupesh", "CSE", 80));
        //Display all students list
        for (int i = 0; i < studentManagement.size(); i++) {
            System.out.println(studentManagement.get(i));
        }
        //search student using student ID
        System.out.println(studentManagement.get(2));

        //update student details 
        studentManagement.set(0, new student(1, "Rodda Charan", "CSD", 99));
         System.out.println(studentManagement.get(0));

         //delete student details
         studentManagement.remove(4);
          System.out.println();
         //Student details above 80 marks
         for (student i : studentManagement) {
            if (i.marks > 80) {
                System.out.println(i);
            }
         }
    }
}
