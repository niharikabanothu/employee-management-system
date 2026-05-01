package com.niharika.ems.service;

import com.niharika.ems.exception.ResourceNotFoundException;
import com.niharika.ems.model.Project;
import com.niharika.ems.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    // Create project
    public Project createProject(Project project) {
        return projectRepository.save(project);
    }

    // Get all projects
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    // Get project by ID
    public Project getProjectById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Project", "id", id));
    }

    // Update project
    public Project updateProject(Long id, Project projectDetails) {
        Project project = getProjectById(id);
        project.setTitle(projectDetails.getTitle());
        project.setDescription(projectDetails.getDescription());
        project.setBudget(projectDetails.getBudget());
        project.setDeadline(projectDetails.getDeadline());
        project.setStatus(projectDetails.getStatus());
        return projectRepository.save(project);
    }

    // Delete project
    public void deleteProject(Long id) {
        Project project = getProjectById(id);
        projectRepository.delete(project);
    }

    // Get projects by status
    public List<Project> getProjectsByStatus(Project.ProjectStatus status) {
        return projectRepository.findByStatus(status);
    }

    // Get projects by employee
    public List<Project> getProjectsByEmployee(Long employeeId) {
        return projectRepository.findByEmployeeId(employeeId);
    }

    // Update project status
    public Project updateProjectStatus(Long id, Project.ProjectStatus status) {
        Project project = getProjectById(id);
        project.setStatus(status);
        return projectRepository.save(project);
    }
}
