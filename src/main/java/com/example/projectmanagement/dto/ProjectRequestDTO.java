package com.example.projectmanagement.dto;

import jakarta.validation.constraints.NotBlank;

public class ProjectRequestDTO {

    @NotBlank(message = "Project name is required")
    private String projectName;

    private String projectDescription;

    public ProjectRequestDTO() {
        // Default constructor for request binding
    }

    public ProjectRequestDTO(String projectName, String projectDescription) {
        this.projectName = projectName;
        this.projectDescription = projectDescription;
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

    @Override
    public String toString() {
        return "ProjectRequestDTO{" +
                "name='" + projectName + '\'' +
                ", description='" + projectDescription + '\'' +
                '}';
    }
}
