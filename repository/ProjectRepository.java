package repository;

import model.Project;
import model.Task;
import model.TaskStatus;
import model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * ProjectRepository handles database operations for Projects.
 */
public class ProjectRepository {

    /**
     * Creates a new project in the database.
     * @param project The project to insert.
     * @return true if successful, false otherwise.
     */
    public boolean createProject(Project project) {
        String sql = "INSERT INTO projects (name, description) VALUES (?, ?)";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, project.getName());
            pstmt.setString(2, project.getDescription());
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves all projects, including their associated tasks.
     * @return List of Projects.
     */
    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        String projectSql = "SELECT * FROM projects";
        String taskSql = "SELECT t.*, u.username, u.password FROM tasks t LEFT JOIN users u ON t.assigned_to = u.id WHERE t.project_id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement projStmt = conn.prepareStatement(projectSql);
             ResultSet projRs = projStmt.executeQuery()) {
            
            while (projRs.next()) {
                int id = projRs.getInt("id");
                String name = projRs.getString("name");
                String description = projRs.getString("description");
                
                Project project = new Project(id, name, description);
                
                // Fetch tasks for this project
                try (PreparedStatement taskStmt = conn.prepareStatement(taskSql)) {
                    taskStmt.setInt(1, id);
                    try (ResultSet taskRs = taskStmt.executeQuery()) {
                        while (taskRs.next()) {
                            int taskId = taskRs.getInt("id");
                            String taskDesc = taskRs.getString("description");
                            String statusStr = taskRs.getString("status");
                            int assignedTo = taskRs.getInt("assigned_to");
                            
                            Task task = new Task(taskId, taskDesc);
                            task.setStatus(TaskStatus.valueOf(statusStr));
                            
                            if (assignedTo > 0) { // If there is an assigned user
                                String username = taskRs.getString("username");
                                String password = taskRs.getString("password");
                                task.setAssignedTo(new Employee(assignedTo, username, password));
                            }
                            
                            project.addTask(task);
                        }
                    }
                }
                
                projects.add(project);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return projects;
    }

    /**
     * Deletes a project by ID.
     * @param id The project ID.
     * @return true if successful.
     */
    public boolean deleteProject(int id) {
        String sql = "DELETE FROM projects WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
