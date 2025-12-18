import java.sql.*;
import java.util.ArrayList;

public class UserDAO {

    // Insert a new user into the database
    public static void insertUser(String nom, String prenom, String email, String password, String club) {
        String checkSql = "SELECT * FROM users WHERE email = ?";
        String insertSql = "INSERT INTO users(nom, prenom, email, password, club) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = database.getConnection()) {

            // Check if user already exists
            try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
                checkStmt.setString(1, email);
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next()) {
                    System.out.println("User already exists: " + email);
                    return;
                }
            }

            // Insert new user
            try (PreparedStatement stmt = conn.prepareStatement(insertSql)) {
                stmt.setString(1, nom);
                stmt.setString(2, prenom);
                stmt.setString(3, email);
                stmt.setString(4, password);
                stmt.setString(5, club);

                int rows = stmt.executeUpdate();
                System.out.println(rows + " user(s) inserted.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Check if a user exists with given email and password
    public static boolean checkUser(String email, String password) {
        return getUserId(email, password) != -1;
    }

    // Return user ID if email/password match, otherwise -1
    public static int getUserId(String email, String password) {
        String sql = "SELECT id FROM users WHERE email = ? AND password = ?";

        try (Connection conn = database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("id"); // return user ID
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1; // user not found
    }

    // New method: Get all users for JTable
    public static Object[][] getAllUsers() {
        ArrayList<Object[]> users = new ArrayList<>();
        String sql = "SELECT id, nom, prenom, email FROM users";

        try (Connection conn = database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Object[] row = new Object[4];
                row[0] = rs.getInt("id");
                row[1] = rs.getString("nom");
                row[2] = rs.getString("prenom");
                row[3] = rs.getString("email");
                users.add(row);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Convert ArrayList to Object[][]
        Object[][] data = new Object[users.size()][];
        for (int i = 0; i < users.size(); i++) {
            data[i] = users.get(i);
        }
        return data;
    }
}
