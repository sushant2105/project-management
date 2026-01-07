package com.example.projectmanagement.dto;

import java.time.LocalDateTime;

public class ProjectResponseDTO {

    private Long projectId;
    private String projectName;
    private String projectDescription;
    private LocalDateTime createdOn;
    private LocalDateTime lastModifiedOn;

    public ProjectResponseDTO(Long projectId,
                              String projectName,
                              String projectDescription,
                              LocalDateTime createdOn,
                              LocalDateTime lastModifiedOn) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.projectDescription = projectDescription;
        this.createdOn = createdOn;
        this.lastModifiedOn = lastModifiedOn;
    }

    public Long getId() {
        return projectId;
    }

    public void setId(Long projectId) {
        this.projectId = projectId;
    }

    public String getName() {
        return projectName;
    }

    public void setName(String projectName) {
        this.projectName = projectName;
    }

    public String getDescription() {
        return projectDescription;
    }

    public void setDescription(String projectDescription) {
        this.projectDescription = projectDescription;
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

    @Override
    public String toString() {
        return "ProjectResponseDTO{" +
                "id=" + projectId +
                ", name='" + projectName + '\'' +
                ", createdAt=" + createdOn +
                ", updatedAt=" + lastModifiedOn +
                '}';
    }
}
