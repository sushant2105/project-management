package com.example.projectmanagement.dto;

import com.example.projectmanagement.model.enums.TaskPriority;
import com.example.projectmanagement.model.enums.TaskStatus;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class TaskRequestDTO {

    @NotBlank(message = "Task title is required")
    private String taskTitle;

    private String taskDescription;

    @NotNull(message = "Status is required (PENDING, IN_PROGRESS, COMPLETED)")
    private TaskStatus taskStatus;

    @NotNull(message = "Priority is required (LOW, MEDIUM, HIGH)")
    private TaskPriority taskPriority;

    @FutureOrPresent(message = "Due date cannot be in the past")
    private LocalDateTime dueOn;

    public TaskRequestDTO() {
        // Default constructor for request binding
    }

    public TaskRequestDTO(String taskTitle,
                          String taskDescription,
                          TaskStatus taskStatus,
                          TaskPriority taskPriority,
                          LocalDateTime dueOn) {
        this.taskTitle = taskTitle;
        this.taskDescription = taskDescription;
        this.taskStatus = taskStatus;
        this.taskPriority = taskPriority;
        this.dueOn = dueOn;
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

    @Override
    public String toString() {
        return "TaskRequestDTO{" +
                "title='" + taskTitle + '\'' +
                ", status=" + taskStatus +
                ", priority=" + taskPriority +
                ", dueDate=" + dueOn +
                '}';
    }
}

