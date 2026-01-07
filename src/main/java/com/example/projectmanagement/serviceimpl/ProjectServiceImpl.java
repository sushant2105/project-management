package com.example.projectmanagement.serviceimpl;

import com.example.projectmanagement.dto.ProjectRequestDTO;
import com.example.projectmanagement.dto.ProjectResponseDTO;
import com.example.projectmanagement.entity.Project;
import com.example.projectmanagement.entity.User;
import com.example.projectmanagement.exceptions.ResourceNotFoundException;
import com.example.projectmanagement.repository.ProjectRepository;
import com.example.projectmanagement.repository.UserRepository;
import com.example.projectmanagement.service.ProjectService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    private User loadUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found: " + username)
                );
    }

    private ProjectResponseDTO toResponse(Project project) {
        return new ProjectResponseDTO(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getCreatedOn(),
                project.getLastModifiedOn()
        );
    }

    @Override
    public ProjectResponseDTO createProject(ProjectRequestDTO request, String username) {

        User user = loadUser(username);

        Project project = new Project();
        project.rename(request.getName());
        project.updateDescription(request.getDescription());
        project.changeUser(user);

        return toResponse(projectRepository.save(project));
    }

    @Override
    public List<ProjectResponseDTO> fetchAllProjects(String username) {

        User user = loadUser(username);

        return projectRepository.findAllByUser(user)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProjectResponseDTO fetchProjectById(Long projectId, String username) {

        User user = loadUser(username);

        Project project = projectRepository.findByIdAndUserId(projectId, user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found or access denied for id: " + projectId
                        )
                );

        return toResponse(project);
    }

    @Override
    @Transactional
    public ProjectResponseDTO modifyProject(Long projectId,
                                            ProjectRequestDTO request,
                                            String username) {

        User user = loadUser(username);

        Project project = projectRepository.findByIdAndUserId(projectId, user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found or access denied for id: " + projectId
                        )
                );

        project.rename(request.getName());
        project.updateDescription(request.getDescription());

        return toResponse(project);
    }

    @Override
    public void removeProject(Long projectId, String username) {

        User user = loadUser(username);

        Project project = projectRepository.findByIdAndUserId(projectId, user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found or access denied for id: " + projectId
                        )
                );

        projectRepository.delete(project);
    }
}

