package view.swing;

import controller.AuthController;
import model.Admin;
import model.Employee;
import model.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * LoginFrame provides the GUI for user authentication.
 */
public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton exitButton;
    
    private AuthController authController;

    public LoginFrame() {
        authController = new AuthController();
        
        setTitle("Project Tracker - Login");
        setSize(350, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        
        initUI();
    }

    private void initUI() {
        // Use a simple layout with padding
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create components
        JLabel userLabel = new JLabel("Username:");
        usernameField = new JTextField();
        
        JLabel passLabel = new JLabel("Password:");
        passwordField = new JPasswordField();
        
        loginButton = new JButton("Login");
        exitButton = new JButton("Exit");

        // Add components to panel
        panel.add(userLabel);
        panel.add(usernameField);
        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(exitButton);

        add(panel);

        // Action Listeners
        exitButton.addActionListener(e -> System.exit(0));

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleLogin();
            }
        });
        
        // Allow pressing Enter to login
        getRootPane().setDefaultButton(loginButton);
    }

    private void handleLogin() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        User loggedInUser = authController.login(username, password);

        if (loggedInUser != null) {
            JOptionPane.showMessageDialog(this, "Welcome, " + loggedInUser.getUsername() + "!", "Login Successful", JOptionPane.INFORMATION_MESSAGE);
            
            // Redirect based on role
            this.dispose(); // Close login window
            
            if (loggedInUser instanceof Admin) {
                new AdminDashboard().setVisible(true);
            } else if (loggedInUser instanceof Employee) {
                new EmployeeDashboard((Employee) loggedInUser).setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password.", "Login Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
