package com.example.projectmanagement.controller;

import com.example.projectmanagement.dto.TaskRequestDTO;
import com.example.projectmanagement.dto.TaskResponseDTO;
import com.example.projectmanagement.service.TaskService;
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
@RequestMapping("/api")
@RequiredArgsConstructor
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/projects/{projectId}/tasks")
    public ResponseEntity<TaskResponseDTO> addTaskToProject(
            @PathVariable Long projectId,
            @Valid @RequestBody TaskRequestDTO request,
            @AuthenticationPrincipal UserDetails principal) {

        TaskResponseDTO createdTask =
                taskService.createTask(projectId, request, principal.getUsername());

        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @GetMapping("/projects/{projectId}/tasks")
    public ResponseEntity<List<TaskResponseDTO>> listProjectTasks(
            @PathVariable Long projectId,
            @AuthenticationPrincipal UserDetails principal) {

        List<TaskResponseDTO> tasks =
                taskService.fetchTasksByProject(projectId, principal.getUsername());

        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/tasks/{taskId}")
    public ResponseEntity<TaskResponseDTO> updateExistingTask(
            @PathVariable Long taskId,
            @Valid @RequestBody TaskRequestDTO request,
            @AuthenticationPrincipal UserDetails principal) {

        TaskResponseDTO updatedTask =
                taskService.modifyTask(taskId, request, principal.getUsername());

        return ResponseEntity.ok(updatedTask);
    }

    @DeleteMapping("/tasks/{taskId}")
    public ResponseEntity<Void> removeTask(
            @PathVariable Long taskId,
            @AuthenticationPrincipal UserDetails principal) {

        taskService.removeTask(taskId, principal.getUsername());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/tasks/search")
    public ResponseEntity<List<TaskResponseDTO>> searchUserTasks(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @AuthenticationPrincipal UserDetails principal) {

        List<TaskResponseDTO> results =
                taskService.searchTasks(keyword, sortBy, principal.getUsername());

        return ResponseEntity.ok(results);
    }
}

