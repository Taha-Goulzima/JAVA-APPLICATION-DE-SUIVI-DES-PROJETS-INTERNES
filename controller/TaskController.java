package controller;

import model.Employee;
import model.Task;
import model.TaskStatus;
import repository.TaskRepository;

import java.util.List;

/**
 * TaskController handles operations related to Task management.
 * Connects to TaskRepository instead of in-memory DataStore.
 */
public class TaskController {

    private TaskRepository taskRepository;

    public TaskController() {
        this.taskRepository = new TaskRepository();
    }

    /**
     * Adds a new task to a specific project.
     * @param projectId The ID of the project to add the task to.
     * @param description The description of the task.
     * @return true if successful, false if inputs invalid.
     */
    public boolean addTaskToProject(int projectId, String description) {
        if (description == null || description.trim().isEmpty()) {
            return false;
        }

        Task newTask = new Task(0, description); // ID 0 is ignored by auto-increment
        return taskRepository.addTask(newTask, projectId);
    }

    /**
     * Assigns a task to an employee.
     * @param taskId The ID of the task.
     * @param employeeId The ID of the employee to assign.
     * @return true if successful, false otherwise.
     */
    public boolean assignTask(int taskId, int employeeId) {
        return taskRepository.assignTaskToEmployee(taskId, employeeId);
    }

    /**
     * Updates the status of a task.
     * @param taskId The ID of the task.
     * @param newStatus The new status to apply.
     * @return true if successful, false otherwise.
     */
    public boolean updateTaskStatus(int taskId, TaskStatus newStatus) {
        if (newStatus == null) {
            return false;
        }
        return taskRepository.updateTaskStatus(taskId, newStatus.name());
    }

    /**
     * Retrieves all tasks assigned to a specific employee.
     * @param employee The employee.
     * @return List of assigned tasks.
     */
    public List<Task> getTasksForEmployee(Employee employee) {
        return taskRepository.getTasksByUser(employee.getId());
    }
}
