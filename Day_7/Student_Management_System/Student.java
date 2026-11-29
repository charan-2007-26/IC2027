package Day_7.Student_Management_System;

public class Student {
    private int Student_id;
    private String Student_name;
    private int age;
    private String department;
    private String email;
    ////constructor
    public Student(int student_id, String student_name, int age, String department, String email) {
        Student_id = student_id;
        Student_name = student_name;
        this.age = age;
        this.department = department;
        this.email = email;
    }
    //setter and getters
    public int getStudent_id() {
        return Student_id;
    }
    public void setStudent_id(int student_id) {
        Student_id = student_id;
    }
    public String getStudent_name() {
        return Student_name;
    }
    public void setStudent_name(String student_name) {
        Student_name = student_name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
     @Override
    public String toString() {
        return "ID: " + Student_id + " | Name: " + Student_name + " | Age: " + age +
               " | Dept: " + department + " | Email: " + email;
    }

    
}
