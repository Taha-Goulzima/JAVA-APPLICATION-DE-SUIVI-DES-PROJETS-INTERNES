package controller;

import model.User;
import repository.DataStore;

/**
 * AuthController handles user authentication logic.
 * Follows MVC by returning data instead of printing.
 */
public class AuthController {

    /**
     * Attempts to log in a user with the provided credentials.
     * @param username The username provided by the user.
     * @param password The password provided by the user.
     * @return The authenticated User object if successful, or null if login fails.
     */
    public User login(String username, String password) {
        // Basic validation
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return null;
        }

        // Iterate through all users in the DataStore to find a match
        for (User user : DataStore.getAllUsers()) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user; // Successful login
            }
        }
        
        return null; // Login failed
    }
}
