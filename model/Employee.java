package model;

/**
 * Employee class representing a standard user in the system.
 * It inherits from the abstract User class.
 */
public class Employee extends User {

    public Employee(int id, String username, String password) {
        super(id, username, password);
    }

    /**
     * Implementing the abstract method from User.
     */
    @Override
    public String getRole() {
        return "Employee";
    }
}
