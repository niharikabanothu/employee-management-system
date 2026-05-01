package com.niharika.ems.controller;

import com.niharika.ems.dto.ApiResponse;
import com.niharika.ems.model.Project;
import com.niharika.ems.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // POST /api/projects
    @PostMapping
    public ResponseEntity<ApiResponse<Project>> createProject(@Valid @RequestBody Project project) {
        Project created = projectService.createProject(project);
        return new ResponseEntity<>(ApiResponse.success("Project created successfully", created), HttpStatus.CREATED);
    }

    // GET /api/projects
    @GetMapping
    public ResponseEntity<ApiResponse<List<Project>>> getAllProjects() {
        List<Project> projects = projectService.getAllProjects();
        return ResponseEntity.ok(ApiResponse.success("Projects fetched successfully", projects));
    }

    // GET /api/projects/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Project>> getProjectById(@PathVariable Long id) {
        Project project = projectService.getProjectById(id);
        return ResponseEntity.ok(ApiResponse.success("Project fetched successfully", project));
    }

    // PUT /api/projects/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Project>> updateProject(@PathVariable Long id,
                                                               @Valid @RequestBody Project project) {
        Project updated = projectService.updateProject(id, project);
        return ResponseEntity.ok(ApiResponse.success("Project updated successfully", updated));
    }

    // DELETE /api/projects/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProject(@PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.ok(ApiResponse.success("Project deleted successfully", null));
    }

    // GET /api/projects/status?status=ACTIVE
    @GetMapping("/status")
    public ResponseEntity<ApiResponse<List<Project>>> getByStatus(@RequestParam Project.ProjectStatus status) {
        List<Project> projects = projectService.getProjectsByStatus(status);
        return ResponseEntity.ok(ApiResponse.success("Projects fetched by status", projects));
    }

    // GET /api/projects/employee/{employeeId}
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<ApiResponse<List<Project>>> getProjectsByEmployee(@PathVariable Long employeeId) {
        List<Project> projects = projectService.getProjectsByEmployee(employeeId);
        return ResponseEntity.ok(ApiResponse.success("Projects fetched for employee", projects));
    }

    // PATCH /api/projects/{id}/status?status=COMPLETED
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Project>> updateStatus(@PathVariable Long id,
                                                              @RequestParam Project.ProjectStatus status) {
        Project updated = projectService.updateProjectStatus(id, status);
        return ResponseEntity.ok(ApiResponse.success("Project status updated", updated));
    }
}
