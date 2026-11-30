package Day_7.Hospital_Patient_Management;

import java.util.List;
import java.util.Scanner;

public class HospitalManagementApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        Doctor sampleDoctor = new Doctor("Dr. Rao", 45, "Cardiology", 800.0);
        sampleDoctor.displayDetails();

        while (true) {
            System.out.println("\n--- Hospital Patient Management ---");
            System.out.println("1. Register Patient");
            System.out.println("2. Display All Patients");
            System.out.println("3. Search Patient by ID");
            System.out.println("4. Update Doctor Assignment");
            System.out.println("5. Delete Patient Record");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Patient Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Disease: ");
                    String disease = scanner.nextLine();
                    System.out.print("Doctor Name: ");
                    String doctor = scanner.nextLine();
                    System.out.print("Consultation Fee: ");
                    double fee = scanner.nextDouble();
                    scanner.nextLine();

                    Patient patient = new Patient(name, age, disease, doctor, fee);
                    if (dao.registerPatient(patient)) {
                        System.out.println("Patient registered successfully.");
                    } else {
                        System.out.println("Failed to register patient.");
                    }
                    break;

                case 2:
                    List<Patient> patients = dao.getAllPatients();
                    if (patients.isEmpty()) {
                        System.out.println("No patient records found.");
                    } else {
                        for (Patient p : patients) {
                            p.displayDetails();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    int searchId = scanner.nextInt();
                    scanner.nextLine();
                    Patient found = dao.getPatientById(searchId);
                    if (found != null) {
                        found.displayDetails();
                    } else {
                        System.out.println("Patient not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("New Doctor Name: ");
                    String newDoctor = scanner.nextLine();
                    System.out.print("New Consultation Fee: ");
                    double newFee = scanner.nextDouble();
                    scanner.nextLine();

                    if (dao.updateDoctorAssignment(updateId, newDoctor, newFee)) {
                        System.out.println("Doctor assignment updated.");
                    } else {
                        System.out.println("Update failed or patient not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Patient ID to delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    if (dao.deletePatient(deleteId)) {
                        System.out.println("Patient record deleted.");
                    } else {
                        System.out.println("Delete failed or patient not found.");
                    }
                    break;

                case 6:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
