import java.util.LinkedList;
import java.util.Scanner;

public class task_7 {
    public static void main(String[] args) {
        LinkedList<Integer> presentEmployees = new LinkedList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Employee Attendance Menu ---");
            System.out.println("1. Check In (Add Employee ID)");
            System.out.println("2. Check Out (Remove Employee ID)");
            System.out.println("3. Display Present Employees");
            System.out.println("4. Search Employee");
            System.out.println("5. Total Employees Present");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Employee ID to check in: ");
                    int checkInId = sc.nextInt();
                    if (!presentEmployees.contains(checkInId)) {
                        presentEmployees.add(checkInId);
                        System.out.println("Employee " + checkInId + " checked in.");
                    } else {
                        System.out.println("Employee " + checkInId + " is already checked in.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Employee ID to check out: ");
                    int checkOutId = sc.nextInt();
                    // Integer.valueOf() ensures we remove by object value, not by index
                    if (presentEmployees.remove(Integer.valueOf(checkOutId))) {
                        System.out.println("Employee " + checkOutId + " checked out.");
                    } else {
                        System.out.println("Employee " + checkOutId + " not found in attendance list.");
                    }
                    break;

                case 3:
                    System.out.println("Currently Present Employees: " + presentEmployees);
                    break;

                case 4:
                    System.out.print("Enter Employee ID to search: ");
                    int searchId = sc.nextInt();
                    if (presentEmployees.contains(searchId)) {
                        System.out.println("Employee " + searchId + " is present.");
                    } else {
                        System.out.println("Employee " + searchId + " is absent.");
                    }
                    break;

                case 5:
                    System.out.println("Total Employees Present: " + presentEmployees.size());
                    break;

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}