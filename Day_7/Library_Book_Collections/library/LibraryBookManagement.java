package library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Scanner;

public class LibraryBookManagement {
    private static final String URL = setting(
            "LIBRARY_BOOKS_DB_URL", "jdbc:mysql://localhost:3306/library_collection_db");
    private static final String USER = setting("LIBRARY_BOOKS_DB_USER", "root");
    private static final String PASSWORD = setting("LIBRARY_BOOKS_DB_PASSWORD", "");

    private static final ArrayList<Book> bookList = new ArrayList<>();
    private static final HashSet<String> uniqueAuthors = new HashSet<>();

    public static void main(String[] args) {
        try {
            initializeSchema();
            loadFromDatabase();
        } catch (SQLException e) {
            System.err.println("Could not initialize library books: " + e.getMessage());
            return;
        }

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(scanner, "Enter choice: ");
                try {
                    switch (choice) {
                        case 1 -> insertBook(scanner);
                        case 2 -> displayAllBooks();
                        case 3 -> displayUniqueAuthors();
                        case 4 -> searchBookById(scanner);
                        case 5 -> displayBooksByCategory(scanner);
                        case 6 -> updateAvailableCopies(scanner);
                        case 7 -> deleteBook(scanner);
                        case 8 -> {
                            loadFromDatabase();
                            System.out.println("Reloaded books from database.");
                        }
                        case 9 -> running = false;
                        default -> System.out.println("Invalid choice. Select an option from 1 to 9.");
                    }
                } catch (SQLException e) {
                    System.err.println("Database operation failed: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println(e.getMessage());
                }
                System.out.println();
            }
        }
        System.out.println("Exiting Library Book Management.");
    }

    private static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static void initializeSchema() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS books (" +
                "book_id INT PRIMARY KEY, " +
                "book_name VARCHAR(150) NOT NULL, " +
                "author VARCHAR(120) NOT NULL, " +
                "category VARCHAR(100) NOT NULL, " +
                "available_copies INT NOT NULL)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    private static void rebuildUniqueAuthors() {
        uniqueAuthors.clear();
        for (Book book : bookList) {
            uniqueAuthors.add(book.getAuthor());
        }
    }

    private static void loadFromDatabase() throws SQLException {
        ArrayList<Book> loadedBooks = new ArrayList<>();
        HashSet<String> loadedAuthors = new HashSet<>();
        String sql = "SELECT book_id, book_name, author, category, available_copies " +
                "FROM books ORDER BY book_id";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet results = statement.executeQuery()) {
            while (results.next()) {
                Book book = new Book(
                        results.getInt("book_id"),
                        results.getString("book_name"),
                        results.getString("author"),
                        results.getString("category"),
                        results.getInt("available_copies"));
                loadedBooks.add(book);
                loadedAuthors.add(book.getAuthor());
            }
        }
        bookList.clear();
        bookList.addAll(loadedBooks);
        uniqueAuthors.clear();
        uniqueAuthors.addAll(loadedAuthors);
    }

    private static void insertBook(Scanner scanner) throws SQLException {
        int id = readPositiveInt(scanner, "Book ID: ");
        String name = readNonEmptyString(scanner, "Book name: ");
        String author = readNonEmptyString(scanner, "Author: ");
        String category = readNonEmptyString(scanner, "Category: ");
        int copies = readNonNegativeInt(scanner, "Available copies: ");

        String sql = "INSERT INTO books (book_id, book_name, author, category, available_copies) " +
                "VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            statement.setString(2, name);
            statement.setString(3, author);
            statement.setString(4, category);
            statement.setInt(5, copies);
            statement.executeUpdate();
        }

        bookList.add(new Book(id, name, author, category, copies));
        uniqueAuthors.add(author);
        System.out.println("Book inserted.");
    }

    private static void displayAllBooks() {
        if (bookList.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        for (Book book : bookList) {
            System.out.println(book);
        }
    }

    private static void displayUniqueAuthors() {
        if (uniqueAuthors.isEmpty()) {
            System.out.println("No authors available.");
            return;
        }
        for (String author : uniqueAuthors) {
            System.out.println(author);
        }
    }

    private static void searchBookById(Scanner scanner) {
        int id = readPositiveInt(scanner, "Enter book ID: ");
        for (Book book : bookList) {
            if (book.getBookId() == id) {
                System.out.println(book);
                return;
            }
        }
        System.out.println("Book not found.");
    }

    private static void displayBooksByCategory(Scanner scanner) {
        String category = readNonEmptyString(scanner, "Enter category: ");
        boolean found = false;
        for (Book book : bookList) {
            if (book.getCategory().equalsIgnoreCase(category)) {
                System.out.println(book);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No books in this category.");
        }
    }

    private static void updateAvailableCopies(Scanner scanner) throws SQLException {
        int id = readPositiveInt(scanner, "Enter book ID: ");
        int copies = readNonNegativeInt(scanner, "Enter new available copies: ");
        String sql = "UPDATE books SET available_copies = ? WHERE book_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, copies);
            statement.setInt(2, id);
            if (statement.executeUpdate() == 0) {
                System.out.println("Book ID not found in database.");
                return;
            }
        }

        for (Book book : bookList) {
            if (book.getBookId() == id) {
                book.setAvailableCopies(copies);
                break;
            }
        }
        System.out.println("Copies updated.");
    }

    private static void deleteBook(Scanner scanner) throws SQLException {
        int id = readPositiveInt(scanner, "Enter book ID to delete: ");
        String sql = "DELETE FROM books WHERE book_id = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);
            if (statement.executeUpdate() == 0) {
                System.out.println("Book ID not found in database.");
                return;
            }
        }

        Iterator<Book> iterator = bookList.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().getBookId() == id) {
                iterator.remove();
                break;
            }
        }
        rebuildUniqueAuthors();
        System.out.println("Book deleted.");
    }

    private static void printMenu() {
        System.out.println("===== LIBRARY BOOK MANAGEMENT =====");
        System.out.println("1. Insert book");
        System.out.println("2. Display all books");
        System.out.println("3. Display unique authors");
        System.out.println("4. Search book by ID");
        System.out.println("5. Display books by category");
        System.out.println("6. Update available copies");
        System.out.println("7. Delete book");
        System.out.println("8. Reload from database");
        System.out.println("9. Exit");
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Value must be greater than zero.");
        }
    }

    private static int readNonNegativeInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value >= 0) {
                return value;
            }
            System.out.println("Value cannot be negative.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid integer.");
            }
        }
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Input cannot be empty.");
        }
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.trim().isEmpty() ? defaultValue : value;
    }
}
