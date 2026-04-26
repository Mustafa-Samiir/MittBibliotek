package repository;

import java.sql.*;

public class MemberRepository {

    public void findAllMembers() {
        String sql = "SELECT id, first_name, last_name, email FROM members";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n--- MEDLEMSREGISTER ---");
            while (rs.next()) {
                System.out.printf("ID: %-3d | Namn: %-20s | Email: %s%n",
                        rs.getInt("id"), rs.getString("first_name") + " " + rs.getString("last_name"), rs.getString("email"));
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public boolean createMember(String fName, String lName, String email) {
        // FIX: CURDATE() för att lösa SQL-felet
        String sql = "INSERT INTO members (first_name, last_name, email, membership_date) VALUES (?, ?, ?, CURDATE())";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, fName); ps.setString(2, lName); ps.setString(3, email);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public void printProfile(int memberId) {
        String sql = "SELECT m.first_name, b.title, l.due_date FROM members m " +
                "LEFT JOIN loans l ON m.id = l.member_id LEFT JOIN books b ON l.book_id = b.id " +
                "WHERE m.id = ? AND (l.return_date IS NULL OR l.id IS NULL)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, memberId);
            ResultSet rs = ps.executeQuery();
            System.out.println("\n--- DIN PROFIL ---");
            while (rs.next()) {
                System.out.println("Namn: " + rs.getString("first_name"));
                String book = rs.getString("title");
                if (book != null) System.out.println("  - Aktivt lån: " + book + " (Förfaller: " + rs.getDate("due_date") + ")");
            }
        } catch (SQLException e) { e.printStackTrace(); }
    }

    public boolean updateEmail(int id, String email) {
        String sql = "UPDATE members SET email = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email); ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }
}