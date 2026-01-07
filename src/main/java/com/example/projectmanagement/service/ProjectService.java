package com.example.projectmanagement.service;

import com.example.projectmanagement.dto.ProjectRequestDTO;
import com.example.projectmanagement.dto.ProjectResponseDTO;

import java.util.List;

public interface ProjectService {

    ProjectResponseDTO createProject(ProjectRequestDTO request, String username);

    List<ProjectResponseDTO> fetchAllProjects(String username);

    ProjectResponseDTO fetchProjectById(Long projectId, String username);

    ProjectResponseDTO modifyProject(Long projectId, ProjectRequestDTO request, String username);

    void removeProject(Long projectId, String username);
}
