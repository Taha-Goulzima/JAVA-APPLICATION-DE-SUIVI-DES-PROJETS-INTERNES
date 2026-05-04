package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Project class representing an internal project.
 * It uses encapsulation and has an association (composition/aggregation) with Task.
 */
public class Project {
    private int id;
    private String name;
    private String description;
    private List<Task> tasks; // Relationship: A Project contains a list of Tasks

    /**
     * Constructor for a Project.
     * Initializes an empty list of tasks.
     * @param id The unique ID of the project.
     * @param name The name of the project.
     * @param description The description of the project.
     */
    public Project(int id, String name, String description) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.tasks = new ArrayList<>();
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<Task> getTasks() {
        return tasks;
    }

    /**
     * Adds a task to the project's task list.
     * @param task The task to add.
     */
    public void addTask(Task task) {
        this.tasks.add(task);
    }

    @Override
    public String toString() {
        return "Project [ID=" + id + ", Name=" + name + ", Description=" + description + ", Total Tasks=" + tasks.size() + "]";
    }
}
