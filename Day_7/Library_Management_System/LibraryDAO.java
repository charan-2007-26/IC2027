package Day_7.Library_Management_System;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LibraryDAO {
    private static final String URL = "jdbc:mysql://localhost:3306/library_db";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public void insertBook(Book book) {
        String sql = "INSERT INTO books (bookId, bookName, author, availableCopies) VALUES (?, ?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, book.getBookId());
            ps.setString(2, book.getBookName());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getAvailableCopies());
            ps.executeUpdate();
            System.out.println("Book inserted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void registerMember(LibraryMember member) {
        String sql = "INSERT INTO members (memberId, memberName, memberType) VALUES (?, ?, ?)";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, member.getMemberId());
            ps.setString(2, member.getMemberName());
            ps.setString(3, member.getMemberType());
            ps.executeUpdate();
            System.out.println("Member registered successfully. Borrow Limit: " + member.calculateBorrowLimit());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Book searchBookById(int bookId) {
        String sql = "SELECT bookId, bookName, author, availableCopies FROM books WHERE bookId = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Book(
                        rs.getInt("bookId"),
                        rs.getString("bookName"),
                        rs.getString("author"),
                        rs.getInt("availableCopies")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean issueBook(int bookId) {
        Book book = searchBookById(bookId);
        if (book == null || book.getAvailableCopies() <= 0) {
            System.out.println("Book unavailable or not found.");
            return false;
        }
        String sql = "UPDATE books SET availableCopies = availableCopies - 1 WHERE bookId = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            int updated = ps.executeUpdate();
            if (updated > 0) {
                System.out.println("Book issued. Remaining copies: " + (book.getAvailableCopies() - 1));
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean returnBook(int bookId) {
        String sql = "UPDATE books SET availableCopies = availableCopies + 1 WHERE bookId = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            int updated = ps.executeUpdate();
            if (updated > 0) {
                System.out.println("Book returned successfully.");
                return true;
            } else {
                System.out.println("Book ID not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT bookId, bookName, author, availableCopies FROM books";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                books.add(new Book(
                    rs.getInt("bookId"),
                    rs.getString("bookName"),
                    rs.getString("author"),
                    rs.getInt("availableCopies")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    public List<Book> getAvailableBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT bookId, bookName, author, availableCopies FROM books WHERE availableCopies > 0";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                books.add(new Book(
                    rs.getInt("bookId"),
                    rs.getString("bookName"),
                    rs.getString("author"),
                    rs.getInt("availableCopies")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }
}