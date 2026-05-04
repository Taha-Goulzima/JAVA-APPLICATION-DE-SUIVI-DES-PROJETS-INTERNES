package controller;

import model.Project;
import repository.DataStore;

import java.util.List;

/**
 * ProjectController handles operations related to Project management.
 * Follows MVC by returning data instead of printing.
 */
public class ProjectController {

    /**
     * Lists all projects in the system.
     * @return List of all projects.
     */
    public List<Project> listAllProjects() {
        return DataStore.getAllProjects();
    }

    /**
     * Creates a new project.
     * @param name The name of the project.
     * @param description The description of the project.
     * @return true if successful, false if inputs were invalid.
     */
    public boolean createProject(String name, String description) {
        // Basic validation
        if (name == null || name.trim().isEmpty() || description == null || description.trim().isEmpty()) {
            return false;
        }

        // Generate a new ID
        int newId = DataStore.getAllProjects().size() + 1;
        
        Project newProject = new Project(newId, name, description);
        DataStore.addProject(newProject);
        
        return true;
    }

    /**
     * Updates an existing project's details.
     * @param projectId The ID of the project to update.
     * @param newName The new name.
     * @param newDescription The new description.
     * @return true if successful, false if project not found.
     */
    public boolean updateProject(int projectId, String newName, String newDescription) {
        Project project = DataStore.getProjectById(projectId);
        
        if (project == null) {
            return false;
        }

        if (newName != null && !newName.trim().isEmpty()) {
            project.setName(newName);
        }
        
        if (newDescription != null && !newDescription.trim().isEmpty()) {
            project.setDescription(newDescription);
        }

        return true;
    }
}
