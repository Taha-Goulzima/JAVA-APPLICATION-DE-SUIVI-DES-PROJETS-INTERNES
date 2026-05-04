package controller;

import model.Employee;
import model.User;
import repository.DataStore;

import java.util.List;

/**
 * UserController handles operations related to User management.
 * Follows MVC by returning data instead of printing.
 */
public class UserController {

    /**
     * Lists all users in the system.
     * @return List of all users.
     */
    public List<User> listAllUsers() {
        return DataStore.getAllUsers();
    }

    /**
     * Creates a new Employee user.
     * @param username The desired username.
     * @param password The desired password.
     * @return true if successful, false if inputs were invalid.
     */
    public boolean createEmployee(String username, String password) {
        // Basic validation
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return false;
        }

        // Generate a new ID
        int newId = DataStore.getAllUsers().size() + 1;
        
        Employee newEmployee = new Employee(newId, username, password);
        DataStore.addUser(newEmployee);
        
        return true;
    }
}
