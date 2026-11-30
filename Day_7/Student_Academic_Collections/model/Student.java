package model;

public class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int age;

    public Student() {
    }

    public Student(int studentId, String studentName, String department, int age) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "ID: " + studentId + " | Name: " + studentName + " | Dept: " + department + " | Age: " + age;
    }
}
