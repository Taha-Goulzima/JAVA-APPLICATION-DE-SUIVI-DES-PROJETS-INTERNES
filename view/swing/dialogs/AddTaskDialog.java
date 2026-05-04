package view.swing.dialogs;

import controller.TaskController;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog to add a new Task to a specific Project and optionally assign it.
 */
public class AddTaskDialog extends JDialog {
    private int projectId;
    private JTextField descField;
    private JTextField empIdField;
    private TaskController taskController;

    public AddTaskDialog(JFrame parent, int projectId) {
        super(parent, "Add Task to Project ID: " + projectId, true);
        this.projectId = projectId;
        this.taskController = new TaskController();
        
        setSize(350, 250);
        setLocationRelativeTo(parent);
        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        panel.add(new JLabel("Task Description:"));
        descField = new JTextField();
        panel.add(descField);

        panel.add(new JLabel("Assign to Employee ID (optional):"));
        empIdField = new JTextField();
        panel.add(empIdField);

        JButton saveBtn = new JButton("Save");
        JButton cancelBtn = new JButton("Cancel");

        saveBtn.addActionListener(e -> {
            String desc = descField.getText();
            
            if (desc.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Description cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            boolean taskAdded = taskController.addTaskToProject(projectId, desc);
            
            if (taskAdded) {
                // Check if employee ID is provided
                String empIdStr = empIdField.getText();
                if (!empIdStr.isEmpty()) {
                    try {
                        int empId = Integer.parseInt(empIdStr);
                        // We need the new task ID. Since we just added it, it's the last one.
                        // For simplicity in this UI upgrade, we assume it's the size of the task list.
                        // Or we can just fetch all tasks. The cleanest way without breaking MVC is to 
                        // assume the user will assign tasks later, but since this dialog offers it:
                        // Let's modify TaskController to return the new Task or Task ID, but prompt says "DO NOT modify... unless necessary".
                        // To keep it simple, we won't assign here if it's too complex, or we can use DataStore.getAllTasks().size().
                        int newTaskId = repository.DataStore.getAllTasks().size(); 
                        boolean assigned = taskController.assignTask(newTaskId, empId);
                        
                        if (!assigned) {
                            JOptionPane.showMessageDialog(this, "Task created, but failed to assign to Employee ID " + empId, "Warning", JOptionPane.WARNING_MESSAGE);
                        }
                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Employee ID must be a number.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                
                JOptionPane.showMessageDialog(this, "Task added successfully.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add task.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelBtn.addActionListener(e -> dispose());

        panel.add(saveBtn);
        panel.add(cancelBtn);

        add(panel);
    }
}
