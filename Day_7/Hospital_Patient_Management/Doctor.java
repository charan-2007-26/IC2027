package Day_7.Hospital_Patient_Management;
public class Doctor extends Person {
    private String specialization;
    private double consultationFee;

    public Doctor(String name, int age, String specialization, double consultationFee) {
        super(name, age);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    @Override
    public void displayDetails() {
        System.out.println("Doctor: " + getName() + " | Age: " + getAge()
                + " | Specialization: " + specialization
                + " | Fee: " + consultationFee);
    }
}

