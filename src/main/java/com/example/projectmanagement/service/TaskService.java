package com.example.projectmanagement.service;

import com.example.projectmanagement.dto.TaskRequestDTO;
import com.example.projectmanagement.dto.TaskResponseDTO;

import java.util.List;

public interface TaskService {

    TaskResponseDTO createTask(Long projectId, TaskRequestDTO request, String username);

    List<TaskResponseDTO> fetchTasksByProject(Long projectId, String username);

    TaskResponseDTO modifyTask(Long taskId, TaskRequestDTO request, String username);

    void removeTask(Long taskId, String username);

    List<TaskResponseDTO> searchTasks(String keyword, String sortBy, String username);
}
