package view;

import controller.AuthController;
import controller.ProjectController;
import controller.TaskController;
import controller.UserController;
import model.Admin;
import model.Employee;
import model.Project;
import model.TaskStatus;
import model.User;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * ConsoleView provides the command-line interface for the user.
 * It strictly handles all input and output (System.out.println), respecting MVC.
 */
public class ConsoleView {
    private Scanner scanner;
    private AuthController authController;
    private UserController userController;
    private ProjectController projectController;
    private TaskController taskController;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
        this.authController = new AuthController();
        this.userController = new UserController();
        this.projectController = new ProjectController();
        this.taskController = new TaskController();
    }

    /**
     * Starts the application by showing the login menu.
     */
    public void start() {
        System.out.println("==================================================");
        System.out.println("   WELCOME TO INTERNAL PROJECT TRACKING SYSTEM");
        System.out.println("==================================================");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Login");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");

            int choice = readIntInput();

            if (choice == 1) {
                handleLogin();
            } else if (choice == 0) {
                System.out.println("Exiting the application. Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    /**
     * Handles the login process and redirects to the appropriate menu.
     */
    private void handleLogin() {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User loggedInUser = authController.login(username, password);

        if (loggedInUser != null) {
            System.out.println("Login successful! Welcome, " + loggedInUser.getUsername());
            if (loggedInUser instanceof Admin) {
                showAdminMenu();
            } else if (loggedInUser instanceof Employee) {
                showEmployeeMenu((Employee) loggedInUser);
            }
        } else {
            System.out.println("Error: Invalid username or password.");
        }
    }

    /**
     * Displays the menu for Admin users.
     */
    private void showAdminMenu() {
        while (true) {
            System.out.println("\n--- ADMIN DASHBOARD ---");
            System.out.println("1. View All Users");
            System.out.println("2. Create New Employee");
            System.out.println("3. View All Projects");
            System.out.println("4. Create New Project");
            System.out.println("5. Add Task to Project");
            System.out.println("6. Assign Task to Employee");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");

            int choice = readIntInput();

            switch (choice) {
                case 1:
                    List<User> users = userController.listAllUsers();
                    if (users.isEmpty()) {
                        System.out.println("No users found.");
                    } else {
                        System.out.println("--- User List ---");
                        for (User user : users) {
                            System.out.println(user.toString());
                        }
                    }
                    break;
                case 2:
                    System.out.print("Enter new employee username: ");
                    String newUsername = scanner.nextLine();
                    System.out.print("Enter new employee password: ");
                    String newPassword = scanner.nextLine();
                    
                    boolean empCreated = userController.createEmployee(newUsername, newPassword);
                    if (empCreated) {
                        System.out.println("Success: Employee created.");
                    } else {
                        System.out.println("Error: Could not create employee. Invalid input.");
                    }
                    break;
                case 3:
                    List<Project> projects = projectController.listAllProjects();
                    if (projects.isEmpty()) {
                        System.out.println("No projects found.");
                    } else {
                        System.out.println("--- Project List ---");
                        for (Project project : projects) {
                            System.out.println(project.toString());
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter project name: ");
                    String projName = scanner.nextLine();
                    System.out.print("Enter project description: ");
                    String projDesc = scanner.nextLine();
                    
                    boolean projCreated = projectController.createProject(projName, projDesc);
                    if (projCreated) {
                        System.out.println("Success: Project '" + projName + "' created.");
                    } else {
                        System.out.println("Error: Could not create project. Invalid input.");
                    }
                    break;
                case 5:
                    System.out.print("Enter Project ID: ");
                    int projectIdForTask = readIntInput();
                    System.out.print("Enter Task Description: ");
                    String taskDesc = scanner.nextLine();
                    
                    boolean taskAdded = taskController.addTaskToProject(projectIdForTask, taskDesc);
                    if (taskAdded) {
                        System.out.println("Success: Task added to project ID " + projectIdForTask + ".");
                    } else {
                        System.out.println("Error: Could not add task. Check project ID and input.");
                    }
                    break;
                case 6:
                    System.out.print("Enter Task ID: ");
                    int taskId = readIntInput();
                    System.out.print("Enter Employee ID: ");
                    int empId = readIntInput();
                    
                    boolean taskAssigned = taskController.assignTask(taskId, empId);
                    if (taskAssigned) {
                        System.out.println("Success: Task ID " + taskId + " assigned to Employee ID " + empId + ".");
                    } else {
                        System.out.println("Error: Could not assign task. Check task ID and employee ID.");
                    }
                    break;
                case 0:
                    System.out.println("Logging out...");
                    return; // Returns to Main Menu
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    /**
     * Displays the menu for Employee users.
     * @param employee The logged-in Employee object.
     */
    private void showEmployeeMenu(Employee employee) {
        while (true) {
            System.out.println("\n--- EMPLOYEE DASHBOARD (" + employee.getUsername() + ") ---");
            System.out.println("1. Update Task Status");
            System.out.println("0. Logout");
            System.out.print("Choose an option: ");

            int choice = readIntInput();

            switch (choice) {
                case 1:
                    System.out.print("Enter Task ID to update: ");
                    int taskId = readIntInput();
                    System.out.println("Select New Status:");
                    System.out.println("1. PENDING");
                    System.out.println("2. IN_PROGRESS");
                    System.out.println("3. COMPLETED");
                    System.out.print("Choice: ");
                    int statusChoice = readIntInput();
                    
                    TaskStatus status = null;
                    if (statusChoice == 1) status = TaskStatus.PENDING;
                    else if (statusChoice == 2) status = TaskStatus.IN_PROGRESS;
                    else if (statusChoice == 3) status = TaskStatus.COMPLETED;
                    
                    if (status != null) {
                        boolean statusUpdated = taskController.updateTaskStatus(taskId, status);
                        if (statusUpdated) {
                            System.out.println("Success: Task status updated.");
                        } else {
                            System.out.println("Error: Could not update task. Check task ID.");
                        }
                    } else {
                        System.out.println("Error: Invalid status choice.");
                    }
                    break;
                case 0:
                    System.out.println("Logging out...");
                    return; // Returns to Main Menu
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    /**
     * Helper method to safely read an integer input without crashing the program
     * when a user types a string instead of a number.
     * @return the integer entered by the user, or -1 if invalid.
     */
    private int readIntInput() {
        try {
            int input = scanner.nextInt();
            scanner.nextLine(); // Consume the leftover newline character
            return input;
        } catch (InputMismatchException e) {
            scanner.nextLine(); // Clear the invalid input from the buffer
            return -1; // Return -1 to indicate invalid input
        }
    }
}
