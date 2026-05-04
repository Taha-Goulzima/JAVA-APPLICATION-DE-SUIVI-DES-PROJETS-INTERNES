package model;

/**
 * Abstract base class for all users in the system.
 * It uses encapsulation with private fields and provides getters and setters.
 */
public abstract class User {
    private int id;
    private String username;
    private String password;

    /**
     * Constructor for a User.
     * @param id The unique ID of the user.
     * @param username The username for login.
     * @param password The password for login.
     */
    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Abstract method that subclasses must implement.
     * This represents polymorphism, as each user type might have a different role name.
     * @return The role name of the user.
     */
    public abstract String getRole();

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", role='" + getRole() + '\'' +
                '}';
    }
}
