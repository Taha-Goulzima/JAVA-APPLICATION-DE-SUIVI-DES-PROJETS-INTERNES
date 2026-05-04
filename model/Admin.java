package model;

/**
 * Admin class representing an administrator in the system.
 * It inherits from the abstract User class.
 */
public class Admin extends User {

    public Admin(int id, String username, String password) {
        super(id, username, password);
    }

    /**
     * Implementing the abstract method from User.
     */
    @Override
    public String getRole() {
        return "Admin";
    }
}
