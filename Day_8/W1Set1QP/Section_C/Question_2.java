package W1Set1QP.Section_C;
class Student{
    int Student_Id;
    String Student_name;
   void  displayDetails(){
    System.out.println("Student id : "+Student_Id);
    System.out.println("Student name : "+Student_name);
   }
}
class ScholarshipStudent extends Student{
    int Student_Id=101;
    String Student_name="Charan";
    double scholarshipAmount=600000.00;
    void displayDetails() {
        System.out.println("Student id="+Student_Id);
        System.out.println("Student name="+Student_name);
         System.out.println("Scholarship amount="+scholarshipAmount);
    }
}

public class Question_2 {
    public static void main(String[] args) {
        

        ScholarshipStudent sss=new ScholarshipStudent();
        sss.displayDetails();
    }
    
}
