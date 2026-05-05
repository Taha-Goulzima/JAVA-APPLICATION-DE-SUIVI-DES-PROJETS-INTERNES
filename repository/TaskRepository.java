package repository;

import model.Task;
import model.TaskStatus;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * TaskRepository handles database operations for Tasks.
 */
public class TaskRepository {

    /**
     * Adds a new task to the database.
     * @param task The task to add.
     * @param projectId The ID of the project this task belongs to.
     * @return true if successful, false otherwise.
     */
    public boolean addTask(Task task, int projectId) {
        String sql = "INSERT INTO tasks (description, status, project_id, assigned_to) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, task.getDescription());
            pstmt.setString(2, task.getStatus().name());
            pstmt.setInt(3, projectId);
            
            if (task.getAssignedTo() != null) {
                pstmt.setInt(4, task.getAssignedTo().getId());
            } else {
                pstmt.setNull(4, java.sql.Types.INTEGER);
            }
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Retrieves all tasks assigned to a specific user.
     * @param userId The ID of the user (employee).
     * @return List of assigned tasks.
     */
    public List<Task> getTasksByUser(int userId) {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks WHERE assigned_to = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String description = rs.getString("description");
                    String statusStr = rs.getString("status");
                    
                    Task task = new Task(id, description);
                    task.setStatus(TaskStatus.valueOf(statusStr));
                    
                    // Note: We don't necessarily load the full Employee object here 
                    // unless required by the view. If required, we'd do a JOIN.
                    tasks.add(task);
                }
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tasks;
    }

    /**
     * Updates the status of a specific task.
     * @param taskId The ID of the task.
     * @param status The new status as a String.
     * @return true if successful.
     */
    public boolean updateTaskStatus(int taskId, String status) {
        String sql = "UPDATE tasks SET status = ? WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, status);
            pstmt.setInt(2, taskId);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Updates the assigned employee of a specific task.
     * @param taskId The ID of the task.
     * @param employeeId The ID of the employee to assign to.
     * @return true if successful.
     */
    public boolean assignTaskToEmployee(int taskId, int employeeId) {
        String sql = "UPDATE tasks SET assigned_to = ? WHERE id = ?";
        
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, employeeId);
            pstmt.setInt(2, taskId);
            
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
