package repository;

import model.Admin;
import model.Employee;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * UserRepository handles database operations for Users.
 */
public class UserRepository {

    /**
     * Adds a new user to the database.
     * @param user The User object to insert.
     * @return true if successful, false otherwise.
     */
    public boolean addUser(User user) {
        String sql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getRole());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves all users from the database.
     * @return List of Users.
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String sql = "SELECT * FROM users";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                int id = rs.getInt("id");
                String username = rs.getString("username");
                String password = rs.getString("password");
                String role = rs.getString("role");
                
                if ("Admin".equalsIgnoreCase(role)) {
                    users.add(new Admin(id, username, password));
                } else {
                    users.add(new Employee(id, username, password));
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    /**
     * Finds a user by their credentials. Used for login.
     * @param username The username.
     * @param password The password.
     * @return The User object if found, null otherwise.
     */
    public User findByUsernameAndPassword(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String role = rs.getString("role");
                    
                    if ("Admin".equalsIgnoreCase(role)) {
                        return new Admin(id, username, password);
                    } else {
                        return new Employee(id, username, password);
                    }
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Not found or error
    }
}
