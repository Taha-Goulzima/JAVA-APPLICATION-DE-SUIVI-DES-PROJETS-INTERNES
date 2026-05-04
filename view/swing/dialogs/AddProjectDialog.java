package view.swing.dialogs;

import controller.ProjectController;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog to add a new Project.
 */
public class AddProjectDialog extends JDialog {
    private JTextField nameField;
    private JTextField descField;
    private ProjectController projectController;

    public AddProjectDialog(JFrame parent, ProjectController controller) {
        super(parent, "Add New Project", true);
        this.projectController = controller;
        
        setSize(350, 200);
        setLocationRelativeTo(parent);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Project Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Description:"));
        descField = new JTextField();
        panel.add(descField);

        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");

        saveBtn.addActionListener(e -> {
            String name = nameField.getText();
            String desc = descField.getText();
            
            if (name.isEmpty() || desc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Fields cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean success = projectController.createProject(name, desc);
            if (success) {
                JOptionPane.showMessageDialog(this, "Project created successfully.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create project.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelBtn.addActionListener(e -> dispose());

        panel.add(saveBtn);
        panel.add(cancelBtn);

        add(panel);
    }
}
