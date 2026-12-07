package Week3_tasks;
class Patient{
    private int PatientID;
    private String name;
    private int age;
    private String disease;
    private double fees;
    public Patient(int patientID, String name, int age, String disease, double fees) {
        PatientID = patientID;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.fees = fees;
    }
    public int getPatientID() {
        return PatientID;
    }
    public void setPatientID(int patientID) {
        PatientID = patientID;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getDisease() {
        return disease;
    }
    public void setDisease(String disease) {
        this.disease = disease;
    }
    public double getFees() {
        return fees;
    }
    public void setFees(double fees) {
        this.fees = fees;
    }
    void patientDetails(){
        System.out.println("Patient ID:"+PatientID+
        "\npatient name:"+name+"\nage : "+age+" \n disease :"+disease+
    "\nconsultation fees :"+fees);
    }

}

public class w3t8 {
    public static void main(String[] args) {
        Patient patient=new Patient(1, "rahul", 19,"fever", 200);
        patient.patientDetails();
    
        
    }
    
}
