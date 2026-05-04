package view.swing;

import controller.ProjectController;
import controller.UserController;
import model.Project;
import model.User;
import view.swing.dialogs.AddProjectDialog;
import view.swing.dialogs.AddTaskDialog;
import view.swing.dialogs.AddUserDialog;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * AdminDashboard provides a tabbed interface for Admin to manage users and projects.
 */
public class AdminDashboard extends JFrame {

    private UserController userController;
    private ProjectController projectController;

    private JTable usersTable;
    private DefaultTableModel usersTableModel;

    private JTable projectsTable;
    private DefaultTableModel projectsTableModel;

    public AdminDashboard() {
        userController = new UserController();
        projectController = new ProjectController();

        setTitle("Admin Dashboard");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
        refreshUsersTable();
        refreshProjectsTable();
    }

    private void initUI() {
        JTabbedPane tabbedPane = new JTabbedPane();

        // Users Panel
        JPanel usersPanel = createUsersPanel();
        tabbedPane.addTab("Manage Users", usersPanel);

        // Projects Panel
        JPanel projectsPanel = createProjectsPanel();
        tabbedPane.addTab("Manage Projects", projectsPanel);

        add(tabbedPane, BorderLayout.CENTER);

        // Bottom panel for Logout
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton logoutButton = new JButton("Logout");
        logoutButton.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });
        bottomPanel.add(logoutButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Table setup
        String[] columnNames = {"ID", "Username", "Role"};
        usersTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only
            }
        };
        usersTable = new JTable(usersTableModel);
        panel.add(new JScrollPane(usersTable), BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addUserBtn = new JButton("Add Employee");
        addUserBtn.addActionListener(e -> {
            AddUserDialog dialog = new AddUserDialog(this, userController);
            dialog.setVisible(true);
            refreshUsersTable(); // Refresh table after dialog closes
        });

        buttonPanel.add(addUserBtn);
        panel.add(buttonPanel, BorderLayout.NORTH);

        return panel;
    }

    private JPanel createProjectsPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Table setup
        String[] columnNames = {"ID", "Name", "Description", "Tasks Count"};
        projectsTableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // read-only
            }
        };
        projectsTable = new JTable(projectsTableModel);
        panel.add(new JScrollPane(projectsTable), BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addProjectBtn = new JButton("Add Project");
        JButton addTaskBtn = new JButton("Add/Assign Task to Selected Project");

        addProjectBtn.addActionListener(e -> {
            AddProjectDialog dialog = new AddProjectDialog(this, projectController);
            dialog.setVisible(true);
            refreshProjectsTable();
        });

        addTaskBtn.addActionListener(e -> {
            int selectedRow = projectsTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a project first.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int projectId = (int) projectsTableModel.getValueAt(selectedRow, 0);
            AddTaskDialog dialog = new AddTaskDialog(this, projectId);
            dialog.setVisible(true);
            refreshProjectsTable(); // Refresh to update task count
        });

        buttonPanel.add(addProjectBtn);
        buttonPanel.add(addTaskBtn);
        panel.add(buttonPanel, BorderLayout.NORTH);

        return panel;
    }

    private void refreshUsersTable() {
        usersTableModel.setRowCount(0); // clear existing
        List<User> users = userController.listAllUsers();
        for (User user : users) {
            Object[] row = {user.getId(), user.getUsername(), user.getRole()};
            usersTableModel.addRow(row);
        }
    }

    private void refreshProjectsTable() {
        projectsTableModel.setRowCount(0);
        List<Project> projects = projectController.listAllProjects();
        for (Project proj : projects) {
            Object[] row = {proj.getId(), proj.getName(), proj.getDescription(), proj.getTasks().size()};
            projectsTableModel.addRow(row);
        }
    }
}
