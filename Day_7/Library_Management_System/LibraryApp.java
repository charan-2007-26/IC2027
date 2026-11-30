package Day_7.Library_Management_System;
import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    public static void main(String[] args) {
        LibraryDAO dao = new LibraryDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Insert Book");
            System.out.println("2. Register Member");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Display All Books");
            System.out.println("7. Display Available Books");
            System.out.println("8. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Book ID: ");
                    int bId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Book Name: ");
                    String bName = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Available Copies: ");
                    int copies = sc.nextInt();
                    dao.insertBook(new Book(bId, bName, author, copies));
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    int mId = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Member Name: ");
                    String mName = sc.nextLine();
                    System.out.print("Type (1 = Student, 2 = Faculty): ");
                    int type = sc.nextInt();
                    LibraryMember member = (type == 2)
                        ? new FacultyMember(mId, mName)
                        : new StudentMember(mId, mName);
                    dao.registerMember(member);
                    break;

                case 3:
                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();
                    Book found = dao.searchBookById(searchId);
                    System.out.println(found != null ? found : "Book not found.");
                    break;

                case 4:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    dao.issueBook(issueId);
                    break;

                case 5:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    dao.returnBook(returnId);
                    break;

                case 6:
                    List<Book> allBooks = dao.getAllBooks();
                    allBooks.forEach(System.out::println);
                    break;

                case 7:
                    List<Book> availableBooks = dao.getAvailableBooks();
                    availableBooks.forEach(System.out::println);
                    break;

                case 8:
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}