package controller;

import model.Employee;
import model.User;
import repository.UserRepository;

import java.util.List;

/**
 * UserController handles operations related to User management.
 * Connects to UserRepository instead of in-memory DataStore.
 */
public class UserController {
    
    private UserRepository userRepository;

    public UserController() {
        this.userRepository = new UserRepository();
    }

    /**
     * Lists all users in the system.
     * @return List of all users.
     */
    public List<User> listAllUsers() {
        return userRepository.getAllUsers();
    }

    /**
     * Creates a new Employee user.
     * @param username The desired username.
     * @param password The desired password.
     * @return true if successful, false if inputs were invalid or DB failed.
     */
    public boolean createEmployee(String username, String password) {
        // Basic validation
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return false;
        }

        // We don't generate IDs anymore, MySQL AUTO_INCREMENT does that.
        // We pass 0 or any dummy ID; the DB ignores it for auto-increment columns if mapped right,
        // but our Employee constructor requires an ID. We can pass 0.
        Employee newEmployee = new Employee(0, username, password);
        return userRepository.addUser(newEmployee);
    }
}
