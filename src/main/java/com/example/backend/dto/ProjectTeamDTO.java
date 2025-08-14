package com.example.backend.dto;

import java.time.LocalDateTime;

public class ProjectTeamDTO {
    private Long id;
    private String roleInProject;
    private LocalDateTime assignedAt;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Team info
    private Long teamId;
    private String teamName;
    private String teamDescription;
    
    // Project info
    private Long projectId;
    private String projectName;

    // Constructors
    public ProjectTeamDTO() {}

    public ProjectTeamDTO(Long id, String roleInProject, LocalDateTime assignedAt, String status,
                         LocalDateTime createdAt, LocalDateTime updatedAt, Long teamId,
                         String teamName, String teamDescription, Long projectId, String projectName) {
        this.id = id;
        this.roleInProject = roleInProject;
        this.assignedAt = assignedAt;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.teamId = teamId;
        this.teamName = teamName;
        this.teamDescription = teamDescription;
        this.projectId = projectId;
        this.projectName = projectName;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoleInProject() {
        return roleInProject;
    }

    public void setRoleInProject(String roleInProject) {
        this.roleInProject = roleInProject;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getTeamId() {
        return teamId;
    }

    public void setTeamId(Long teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public String getTeamDescription() {
        return teamDescription;
    }

    public void setTeamDescription(String teamDescription) {
        this.teamDescription = teamDescription;
    }

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }
}
