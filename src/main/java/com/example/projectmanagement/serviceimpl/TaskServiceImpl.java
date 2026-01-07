package com.example.projectmanagement.serviceimpl;

import com.example.projectmanagement.dto.TaskRequestDTO;
import com.example.projectmanagement.dto.TaskResponseDTO;
import com.example.projectmanagement.entity.Project;
import com.example.projectmanagement.entity.Task;
import com.example.projectmanagement.entity.User;
import com.example.projectmanagement.exceptions.ResourceNotFoundException;
import com.example.projectmanagement.repository.ProjectRepository;
import com.example.projectmanagement.repository.TaskRepository;
import com.example.projectmanagement.repository.UserRepository;
import com.example.projectmanagement.service.TaskService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private UserRepository userRepository;

    private User resolveUser(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found: " + username)
                );
    }

    private TaskResponseDTO toResponse(Task task) {
        return new TaskResponseDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate(),
                task.getCreatedOn(),
                task.getLastUpdatedOn(),
                task.getProject().getId()
        );
    }

    @Override
    public TaskResponseDTO createTask(Long projectId,
                                      TaskRequestDTO request,
                                      String username) {

        User user = resolveUser(username);

        Project project = projectRepository.findByIdAndUserId(projectId, user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found or access denied for id: " + projectId
                        )
                );

        Task task = new Task();
        task.rename(request.getTitle());
        task.reviseDescription(request.getDescription());
        task.updateStatus(request.getStatus());
        task.updatePriority(request.getPriority());
        task.reschedule(request.getDueDate());
        task.attachToProject(project);

        return toResponse(taskRepository.save(task));
    }

    @Override
    public List<TaskResponseDTO> fetchTasksByProject(Long projectId, String username) {

        User user = resolveUser(username);

        projectRepository.findByIdAndUserId(projectId, user.getId())
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Project not found or access denied for id: " + projectId
                        )
                );

        Pageable pageable = Pageable.unpaged();

        return taskRepository.findAllByProjectId(projectId, pageable)
                .getContent()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public TaskResponseDTO modifyTask(Long taskId,
                                      TaskRequestDTO request,
                                      String username) {

        User user = resolveUser(username);

        Task task = taskRepository.findByIdAndProjectUser(taskId, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found or access denied for id: " + taskId
                        )
                );

        task.rename(request.getTitle());
        task.reviseDescription(request.getDescription());
        task.updateStatus(request.getStatus());
        task.updatePriority(request.getPriority());
        task.reschedule(request.getDueDate());

        return toResponse(task);
    }

    @Override
    public void removeTask(Long taskId, String username) {

        User user = resolveUser(username);

        Task task = taskRepository.findByIdAndProjectUser(taskId, user)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Task not found or access denied for id: " + taskId
                        )
                );

        taskRepository.delete(task);
    }

    @Override
    public List<TaskResponseDTO> searchTasks(String keyword,
                                             String sortBy,
                                             String username) {

        User user = resolveUser(username);

        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }

        Sort sortOrder;
        if ("dueDate".equalsIgnoreCase(sortBy)) {
            sortOrder = Sort.by(Sort.Direction.ASC, "dueDate");
        } else if ("priority".equalsIgnoreCase(sortBy)) {
            sortOrder = Sort.by(Sort.Direction.DESC, "priority");
        } else {
            sortOrder = Sort.by(Sort.Direction.ASC, "createdOn");
        }

        Pageable pageable = PageRequest.of(0, 100, sortOrder);
        String pattern = "%" + keyword.toLowerCase() + "%";

        Page<Task> result = taskRepository.findTasksByUserAndKeyword(
                user,
                pattern,
                pageable
        );

        return result.getContent()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}

