package view.swing;

import controller.TaskController;
import model.Employee;
import model.Task;
import model.TaskStatus;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * EmployeeDashboard provides the GUI for an Employee to view and update their assigned tasks.
 */
public class EmployeeDashboard extends JFrame {

    private Employee employee;
    private TaskController taskController;

    private JTable tasksTable;
    private DefaultTableModel tasksTableModel;

    public EmployeeDashboard(Employee employee) {
        this.employee = employee;
        this.taskController = new TaskController();

        setTitle("Employee Dashboard - " + employee.getUsername());
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        refreshTasksTable();
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Header
        JLabel headerLabel = new JLabel("Your Assigned Tasks", SwingConstants.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 18));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(headerLabel, BorderLayout.NORTH);

        // Table setup
        String[] columnNames = {"Task ID", "Description", "Status"};
        tasksTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only
            }
        };
        tasksTable = new JTable(tasksTableModel);
        add(new JScrollPane(tasksTable), BorderLayout.CENTER);

        // Bottom panel for Actions and Logout
        JPanel bottomPanel = new JPanel(new BorderLayout());
        
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton updateStatusBtn = new JButton("Update Selected Task Status");
        updateStatusBtn.addActionListener(e -> handleUpdateStatus());
        actionPanel.add(updateStatusBtn);

        JPanel logoutPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });
        logoutPanel.add(logoutButton);

        bottomPanel.add(actionPanel, BorderLayout.WEST);
        bottomPanel.add(logoutPanel, BorderLayout.EAST);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void handleUpdateStatus() {
        int selectedRow = tasksTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a task to update.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int taskId = (int) tasksTableModel.getValueAt(selectedRow, 0);
        
        // Show status options
        TaskStatus[] statuses = TaskStatus.values();
        TaskStatus newStatus = (TaskStatus) JOptionPane.showInputDialog(
                this,
                "Select new status:",
                "Update Status",
                JOptionPane.QUESTION_MESSAGE,
                null,
                statuses,
                statuses[0]
        );

        if (newStatus != null) {
            boolean success = taskController.updateTaskStatus(taskId, newStatus);
            if (success) {
                JOptionPane.showMessageDialog(this, "Status updated successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
                refreshTasksTable();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update status.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void refreshTasksTable() {
        tasksTableModel.setRowCount(0); // clear existing
        List<Task> tasks = taskController.getTasksForEmployee(employee);
        for (Task task : tasks) {
            Object[] row = {task.getId(), task.getDescription(), task.getStatus()};
            tasksTableModel.addRow(row);
        }
    }
}
