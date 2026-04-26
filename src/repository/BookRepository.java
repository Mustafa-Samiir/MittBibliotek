package repository;

import models.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {

    public List<Book> findAll() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) { books.add(mapResultSetToBook(rs)); }
        } catch (SQLException e) { e.printStackTrace(); }
        return books;
    }

    public List<Book> searchBooks(String keyword) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT * FROM books WHERE title LIKE ? OR isbn LIKE ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) { books.add(mapResultSetToBook(rs)); }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return books;
    }

    public List<Book> findByCategory(String categoryName) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.* FROM books b " +
                "JOIN book_categories bc ON b.id = bc.book_id " +
                "JOIN categories c ON bc.category_id = c.id " +
                "WHERE c.name LIKE ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + categoryName + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) { books.add(mapResultSetToBook(rs)); }
        } catch (SQLException e) { e.printStackTrace(); }
        return books;
    }

    public boolean addBook(String title, String isbn, int year, int copies) {
        String sql = "INSERT INTO books (title, isbn, year_published, total_copies, available_copies) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title); ps.setString(2, isbn); ps.setInt(3, year);
            ps.setInt(4, copies); ps.setInt(5, copies);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean updateBook(int id, String title, String isbn) {
        String sql = "UPDATE books SET title = ?, isbn = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, title); ps.setString(2, isbn); ps.setInt(3, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean deleteBook(int id) {
        String sql = "DELETE FROM books WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id); return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean addAuthor(String firstName, String lastName) {
        String sql = "INSERT INTO authors (first_name, last_name) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, firstName); ps.setString(2, lastName);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean updateAuthor(int id, String firstName, String lastName) {
        String sql = "UPDATE authors SET first_name = ?, last_name = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, firstName); ps.setString(2, lastName); ps.setInt(3, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public boolean linkBookToCategory(int bookId, int categoryId) {
        String sql = "INSERT INTO book_categories (book_id, category_id) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId); ps.setInt(2, categoryId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public String borrowBook(int bookId, int memberId) {
        String insertLoan = "INSERT INTO loans (book_id, member_id, loan_date, due_date) VALUES (?, ?, CURDATE(), DATE_ADD(CURDATE(), INTERVAL 14 DAY))";
        String updateBook = "UPDATE books SET available_copies = available_copies - 1 WHERE id = ? AND available_copies > 0";
        try (Connection conn = DatabaseConfig.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psL = conn.prepareStatement(insertLoan);
                 PreparedStatement psB = conn.prepareStatement(updateBook)) {
                psL.setInt(1, bookId); psL.setInt(2, memberId); psL.executeUpdate();
                psB.setInt(1, bookId);
                if (psB.executeUpdate() > 0) { conn.commit(); return "Lån registrerat!"; }
                conn.rollback();
            } catch (SQLException e) { conn.rollback(); throw e; }
        } catch (SQLException e) { e.printStackTrace(); }
        return "Lån misslyckades.";
    }

    public String returnBook(int bookId, int memberId) {
        String updateLoan = "UPDATE loans SET return_date = CURDATE() WHERE book_id = ? AND member_id = ? AND return_date IS NULL LIMIT 1";
        String updateBook = "UPDATE books SET available_copies = available_copies + 1 WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psL = conn.prepareStatement(updateLoan);
                 PreparedStatement psB = conn.prepareStatement(updateBook)) {
                psL.setInt(1, bookId); psL.setInt(2, memberId);
                if (psL.executeUpdate() > 0) {
                    psB.setInt(1, bookId); psB.executeUpdate();
                    conn.commit(); return "Återlämning klar!";
                }
                conn.rollback();
            } catch (SQLException e) { conn.rollback(); throw e; }
        } catch (SQLException e) { e.printStackTrace(); }
        return "Hittade inget aktivt lån.";
    }

    // NYTT KRAV: Förläng lån
    public String extendLoan(int bookId, int memberId) {
        String sql = "UPDATE loans SET due_date = DATE_ADD(due_date, INTERVAL 14 DAY) WHERE book_id = ? AND member_id = ? AND return_date IS NULL";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId); ps.setInt(2, memberId);
            return ps.executeUpdate() > 0 ? "Lånet förlängt med 14 dagar!" : "Hittade inget aktivt lån att förlänga.";
        } catch (SQLException e) { e.printStackTrace(); return "Fel vid förlängning."; }
    }

    // NYTT KRAV: Visa alla lån
    public void findAllActiveLoans() {
        String sql = "SELECT l.book_id, b.title, m.first_name, l.due_date FROM loans l " +
                "JOIN books b ON l.book_id = b.id JOIN members m ON l.member_id = m.id WHERE l.return_date IS NULL";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- ALLA AKTIVA LÅN ---");
            while (rs.next()) {
                System.out.printf("Bok-ID: %-3d | Titel: %-20s | Låntagare: %-10s | Förfaller: %s%n",
                        rs.getInt("book_id"), rs.getString("title"), rs.getString("first_name"), rs.getDate("due_date"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    private Book mapResultSetToBook(ResultSet rs) throws SQLException {
        return new Book(rs.getInt("id"), rs.getString("title"), rs.getString("isbn"),
                rs.getInt("year_published"), rs.getInt("total_copies"), rs.getInt("available_copies"),
                "", "", 0);
    }
}