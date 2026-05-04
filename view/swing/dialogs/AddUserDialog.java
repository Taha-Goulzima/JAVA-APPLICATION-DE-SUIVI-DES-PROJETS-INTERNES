package view.swing.dialogs;

import controller.UserController;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog to add a new Employee user.
 */
public class AddUserDialog extends JDialog {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private UserController userController;

    public AddUserDialog(JFrame parent, UserController controller) {
        super(parent, "Add New Employee", true);
        this.userController = controller;
        
        setSize(300, 200);
        setLocationRelativeTo(parent);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");

        saveBtn.addActionListener(e -> {
            String user = usernameField.getText();
            String pass = new String(passwordField.getPassword());
            
            if (user.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fields cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = userController.createEmployee(user, pass);
            if (success) {
                JOptionPane.showMessageDialog(this, "Employee created successfully.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create employee.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelBtn.addActionListener(e -> dispose());

        panel.add(saveBtn);
        panel.add(cancelBtn);

        add(panel);
    }
}
