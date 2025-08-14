package com.example.backend.dto;

import java.time.LocalDate;
import java.util.List;

public class ProjectDTO {
    private Long projectId;
    private String projectName;
    private String description;
    private String status;
    private String priority;
    private String progress;
    private LocalDate startDate;
    private LocalDate endDate;
    private float budget;
    private LocalDate createdAt;
    private LocalDate updatedAt;

    private Long companyId;
    private String companyName;
    private Long departmentId;
    private String departmentName;
    
    // Lists for related entities
    private List<ProjectUserDTO> projectUsers;
    private List<ProjectTeamDTO> projectTeams;

    // Constructors
    public ProjectDTO() {}

    public ProjectDTO(Long projectId, String projectName, String description, String status,
                     String priority, String progress, LocalDate startDate, LocalDate endDate,
                     float budget, LocalDate createdAt, LocalDate updatedAt, Long companyId,
                     String companyName, Long departmentId, String departmentName) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.progress = progress;
        this.startDate = startDate;
        this.endDate = endDate;
        this.budget = budget;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.companyId = companyId;
        this.companyName = companyName;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    // Getters and Setters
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getProgress() {
        return progress;
    }

    public void setProgress(String progress) {
        this.progress = progress;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public float getBudget() {
        return budget;
    }

    public void setBudget(float budget) {
        this.budget = budget;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public List<ProjectUserDTO> getProjectUsers() {
        return projectUsers;
    }

    public void setProjectUsers(List<ProjectUserDTO> projectUsers) {
        this.projectUsers = projectUsers;
    }

    public List<ProjectTeamDTO> getProjectTeams() {
        return projectTeams;
    }

    public void setProjectTeams(List<ProjectTeamDTO> projectTeams) {
        this.projectTeams = projectTeams;
    }
}
