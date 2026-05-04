package repository;

import model.Admin;
import model.Employee;
import model.Project;
import model.Task;
import model.User;

import java.util.ArrayList;
import java.util.List;

/**
 * DataStore acts as an in-memory database using ArrayLists.
 * It contains static data and methods to simulate database operations.
 */
public class DataStore {

    // Simulating database tables with ArrayLists
    private static List<User> users = new ArrayList<>();
    private static List<Project> projects = new ArrayList<>();
    private static List<Task> allTasks = new ArrayList<>(); // Optional: flat list of all tasks for easy tracking

    // Static initialization block to populate dummy data when the class is loaded
    static {
        // 1 Admin
        Admin admin = new Admin(1, "admin", "admin123");
        users.add(admin);

        // 2 Employees
        Employee emp1 = new Employee(2, "alice", "pass123");
        Employee emp2 = new Employee(3, "bob", "pass123");
        users.add(emp1);
        users.add(emp2);

        // 1 Project
        Project project1 = new Project(1, "Website Redesign", "Overhaul the main company website.");
        
        // Tasks for the project
        Task task1 = new Task(1, "Design Homepage UI");
        task1.setAssignedTo(emp1);
        
        Task task2 = new Task(2, "Develop Backend API");
        task2.setAssignedTo(emp2);

        // Add tasks to project and the flat list
        project1.addTask(task1);
        project1.addTask(task2);
        
        allTasks.add(task1);
        allTasks.add(task2);

        // Save project
        projects.add(project1);
    }

    // --- Database Simulation Methods ---

    /**
     * Retrieves all users.
     * @return List of all users.
     */
    public static List<User> getAllUsers() {
        return users;
    }

    /**
     * Retrieves all projects.
     * @return List of all projects.
     */
    public static List<Project> getAllProjects() {
        return projects;
    }

    /**
     * Retrieves all tasks in the system.
     * @return List of all tasks.
     */
    public static List<Task> getAllTasks() {
        return allTasks;
    }

    /**
     * Finds a user by their ID.
     * @param id The ID to search for.
     * @return The User object if found, otherwise null.
     */
    public static User getUserById(int id) {
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null; // Not found
    }

    /**
     * Finds a project by its ID.
     * @param id The ID to search for.
     * @return The Project object if found, otherwise null.
     */
    public static Project getProjectById(int id) {
        for (Project project : projects) {
            if (project.getId() == id) {
                return project;
            }
        }
        return null; // Not found
    }

    /**
     * Finds a task by its ID.
     * @param id The ID to search for.
     * @return The Task object if found, otherwise null.
     */
    public static Task getTaskById(int id) {
        for (Task task : allTasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null; // Not found
    }

    // Additional helper methods to add new records dynamically
    
    public static void addUser(User user) {
        users.add(user);
    }

    public static void addProject(Project project) {
        projects.add(project);
    }

    public static void addTask(Task task) {
        allTasks.add(task);
    }
}
