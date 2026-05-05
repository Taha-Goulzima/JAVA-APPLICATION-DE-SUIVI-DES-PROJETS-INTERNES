package repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseManager handles the JDBC connection to the MySQL database.
 */
public class DatabaseManager {

    // Update these constants if your database configuration differs
    private static final String URL = "jdbc:mysql://localhost:3306/project_tracker";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // Leave empty for XAMPP defaults, or enter your password

    /**
     * Gets a connection to the database.
     * @return Connection object
     * @throws SQLException if a database access error occurs
     */
    public static Connection getConnection() throws SQLException {
        try {
            // Ensure the JDBC driver is loaded (optional in newer JDBC, but safe)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found. Please add it to your classpath.");
            e.printStackTrace();
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
