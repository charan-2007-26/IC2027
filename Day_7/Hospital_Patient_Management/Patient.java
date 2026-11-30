package Day_7.Hospital_Patient_Management;

public class Patient extends Person {
    private int patientId;
    private String disease;
    private String doctorName;
    private double consultationFee;

    public Patient() {
        super("", 0);
    }

    public Patient(int patientId, String patientName, int age, String disease, String doctorName, double consultationFee) {
        super(patientName, age);
        this.patientId = patientId;
        this.disease = disease;
        this.doctorName = doctorName;
        this.consultationFee = consultationFee;
    }

    public Patient(String patientName, int age, String disease, String doctorName, double consultationFee) {
        super(patientName, age);
        this.disease = disease;
        this.doctorName = doctorName;
        this.consultationFee = consultationFee;
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    @Override
    public void displayDetails() {
        System.out.println("ID: " + patientId
                + " | Name: " + getName()
                + " | Age: " + getAge()
                + " | Disease: " + disease
                + " | Doctor: " + doctorName
                + " | Fee: " + consultationFee);
    }
}