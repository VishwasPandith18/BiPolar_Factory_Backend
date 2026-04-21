package com.bipolarfactory.controller;

import com.bipolarfactory.dto.ApiResponse;
import com.bipolarfactory.model.Project;
import com.bipolarfactory.service.ProjectService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Project>>> getAllProjects(
            @RequestParam(required = false) String category) {
        List<Project> projects = (category != null && !category.isBlank())
                ? projectService.getProjectsByCategory(category)
                : projectService.getAllProjects();
        return ResponseEntity.ok(ApiResponse.success("Projects fetched", projects));
    }

    @GetMapping("/featured")
    public ResponseEntity<ApiResponse<List<Project>>> getFeaturedProjects() {
        List<Project> projects = projectService.getFeaturedProjects();
        return ResponseEntity.ok(ApiResponse.success("Featured projects", projects));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Project>> getProjectById(@PathVariable String id) {
        Project project = projectService.getProjectById(id);
        return ResponseEntity.ok(ApiResponse.success("Project found", project));
    }
}
