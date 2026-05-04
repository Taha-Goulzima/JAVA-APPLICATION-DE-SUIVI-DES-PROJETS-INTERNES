package controller;

import model.Employee;
import model.Project;
import model.Task;
import model.TaskStatus;
import model.User;
import repository.DataStore;

/**
 * TaskController handles operations related to Task management.
 * Follows MVC by returning data instead of printing.
 */
public class TaskController {

    /**
     * Adds a new task to a specific project.
     * @param projectId The ID of the project to add the task to.
     * @param description The description of the task.
     * @return true if successful, false if project not found or inputs invalid.
     */
    public boolean addTaskToProject(int projectId, String description) {
        if (description == null || description.trim().isEmpty()) {
            return false;
        }

        Project project = DataStore.getProjectById(projectId);
        if (project == null) {
            return false;
        }

        int newTaskId = DataStore.getAllTasks().size() + 1;
        Task newTask = new Task(newTaskId, description);
        
        project.addTask(newTask);
        DataStore.addTask(newTask); // Also add to the global tracking list

        return true;
    }

    /**
     * Assigns a task to an employee.
     * @param taskId The ID of the task.
     * @param employeeId The ID of the employee to assign.
     * @return true if successful, false if task or employee not found.
     */
    public boolean assignTask(int taskId, int employeeId) {
        Task task = DataStore.getTaskById(taskId);
        if (task == null) {
            return false;
        }

        User user = DataStore.getUserById(employeeId);
        if (user == null || !(user instanceof Employee)) {
            return false;
        }

        task.setAssignedTo((Employee) user);
        return true;
    }

    /**
     * Updates the status of a task.
     * @param taskId The ID of the task.
     * @param newStatus The new status to apply.
     * @return true if successful, false if task not found or status invalid.
     */
    public boolean updateTaskStatus(int taskId, TaskStatus newStatus) {
        Task task = DataStore.getTaskById(taskId);
        if (task == null || newStatus == null) {
            return false;
        }

        task.setStatus(newStatus);
        return true;
    }

    /**
     * Retrieves all tasks assigned to a specific employee.
     * @param employee The employee.
     * @return List of assigned tasks.
     */
    public java.util.List<Task> getTasksForEmployee(Employee employee) {
        java.util.List<Task> assignedTasks = new java.util.ArrayList<>();
        for (Task task : DataStore.getAllTasks()) {
            if (task.getAssignedTo() != null && task.getAssignedTo().getId() == employee.getId()) {
                assignedTasks.add(task);
            }
        }
        return assignedTasks;
    }
}
