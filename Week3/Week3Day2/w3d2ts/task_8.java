import java.util.LinkedList;
import java.util.Scanner;

public class task_8 {
    public static void main(String[] args) {
        LinkedList<String> browser=new LinkedList<>();
        Scanner sc=new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Employee Attendance Menu ---");
            System.out.println("1. Add visited website urls)");
            System.out.println("2. remeove a particular url)");
            System.out.println("3. display browser history");
            System.out.println("4. display the most recently visited website");
            System.out.println("5. clear all browser history");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter url ");
                    String urls = sc.next();
                    
                        browser.add(urls);
                        
                    break;

                case 2:
                    System.out.print("Enter url to remove ");
                    String url=sc.next();
                    // Integer.valueOf() ensures we remove by object value, not by index
                    browser.remove(url);
                    break;

                case 3:
                    System.out.println("browser history: " + browser);
                    break;

                case 4:
                    System.out.println("Recent history");
                    System.out.println(browser.getLast());
                    break;

                case 5:
                     browser.clear();
                   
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
