package com.example.projectmanagement.controller;

import com.example.projectmanagement.dto.ProjectRequestDTO;
import com.example.projectmanagement.dto.ProjectResponseDTO;
import com.example.projectmanagement.service.ProjectService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@RequiredArgsConstructor
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> fetchProjects(
            @AuthenticationPrincipal UserDetails principal) {

        List<ProjectResponseDTO> projects =
                projectService.fetchAllProjects(principal.getUsername());

        return ResponseEntity.ok(projects);
    }

    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createNewProject(
            @Valid @RequestBody ProjectRequestDTO request,
            @AuthenticationPrincipal UserDetails principal) {

        ProjectResponseDTO createdProject =
                projectService.createProject(request, principal.getUsername());

        return ResponseEntity.status(HttpStatus.CREATED).body(createdProject);
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> fetchProjectById(
            @PathVariable Long projectId,
            @AuthenticationPrincipal UserDetails principal) {

        ProjectResponseDTO project =
                projectService.fetchProjectById(projectId, principal.getUsername());

        return ResponseEntity.ok(project);
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> updateExistingProject(
            @PathVariable Long projectId,
            @Valid @RequestBody ProjectRequestDTO request,
            @AuthenticationPrincipal UserDetails principal) {

        ProjectResponseDTO updatedProject =
                projectService.modifyProject(projectId, request, principal.getUsername());

        return ResponseEntity.ok(updatedProject);
    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void> removeProject(
            @PathVariable Long projectId,
            @AuthenticationPrincipal UserDetails principal) {

        projectService.removeProject(projectId, principal.getUsername());
        return ResponseEntity.noContent().build();
    }
}
