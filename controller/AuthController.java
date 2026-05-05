package controller;

import model.User;
import repository.UserRepository;

/**
 * AuthController handles user authentication logic.
 * Connects to UserRepository instead of in-memory DataStore.
 */
public class AuthController {
    
    private UserRepository userRepository;

    public AuthController() {
        this.userRepository = new UserRepository();
    }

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

        // Query the database via the repository
        return userRepository.findByUsernameAndPassword(username, password);
    }
}
