package model;

/**
 * Task class representing a piece of work within a Project.
 * It uses encapsulation and has an association with an Employee (assigned User).
 */
public class Task {
    private int id;
    private String description;
    private TaskStatus status;
    private Employee assignedTo; // Association: A task can be assigned to an Employee

    /**
     * Constructor for a Task.
     * @param id The unique ID of the task.
     * @param description The description of the work.
     */
    public Task(int id, String description) {
        this.id = id;
        this.description = description;
        this.status = TaskStatus.PENDING; // Default status
        this.assignedTo = null; // Unassigned by default
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public Employee getAssignedTo() {
        return assignedTo;
    }

    public void setAssignedTo(Employee assignedTo) {
        this.assignedTo = assignedTo;
    }

    @Override
    public String toString() {
        String assigneeName = (assignedTo != null) ? assignedTo.getUsername() : "Unassigned";
        return "Task [ID=" + id + ", Description=" + description + ", Status=" + status + ", Assigned To=" + assigneeName + "]";
    }
}
