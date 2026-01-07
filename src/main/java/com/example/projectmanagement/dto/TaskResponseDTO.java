package com.example.projectmanagement.dto;

import com.example.projectmanagement.model.enums.TaskPriority;
import com.example.projectmanagement.model.enums.TaskStatus;

import java.time.LocalDateTime;

public class TaskResponseDTO {

    private Long taskId;
    private String taskTitle;
    private String taskDescription;
    private TaskStatus taskStatus;
    private TaskPriority taskPriority;
    private LocalDateTime dueOn;
    private LocalDateTime createdOn;
    private LocalDateTime lastModifiedOn;
    private Long relatedProjectId;

    public TaskResponseDTO(Long taskId,
                           String taskTitle,
                           String taskDescription,
                           TaskStatus taskStatus,
                           TaskPriority taskPriority,
                           LocalDateTime dueOn,
                           LocalDateTime createdOn,
                           LocalDateTime lastModifiedOn,
                           Long relatedProjectId) {
        this.taskId = taskId;
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;
        this.taskStatus = taskStatus;
        this.taskPriority = taskPriority;
        this.dueOn = dueOn;
        this.createdOn = createdOn;
        this.lastModifiedOn = lastModifiedOn;
        this.relatedProjectId = relatedProjectId;
    }

    public Long getId() {
        return taskId;
    }

    public void setId(Long taskId) {
        this.taskId = taskId;
    }

    public String getTitle() {
        return taskTitle;
    }

    public void setTitle(String taskTitle) {
        this.taskTitle = taskTitle;
    }

    public String getDescription() {
        return taskDescription;
    }

    public void setDescription(String taskDescription) {
        this.taskDescription = taskDescription;
    }

    public TaskStatus getStatus() {
        return taskStatus;
    }

    public void setStatus(TaskStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

    public TaskPriority getPriority() {
        return taskPriority;
    }

    public void setPriority(TaskPriority taskPriority) {
        this.taskPriority = taskPriority;
    }

    public LocalDateTime getDueDate() {
        return dueOn;
    }

    public void setDueDate(LocalDateTime dueOn) {
        this.dueOn = dueOn;
    }

    public LocalDateTime getCreatedAt() {
        return createdOn;
    }

    public void setCreatedAt(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    public LocalDateTime getUpdatedAt() {
        return lastModifiedOn;
    }

    public void setUpdatedAt(LocalDateTime lastModifiedOn) {
        this.lastModifiedOn = lastModifiedOn;
    }

    public Long getProjectId() {
        return relatedProjectId;
    }

    public void setProjectId(Long relatedProjectId) {
        this.relatedProjectId = relatedProjectId;
    }

    @Override
    public String toString() {
        return "TaskResponseDTO{" +
                "id=" + taskId +
                ", title='" + taskTitle + '\'' +
                ", status=" + taskStatus +
                ", priority=" + taskPriority +
                ", dueDate=" + dueOn +
                ", projectId=" + relatedProjectId +
                '}';
    }
}
