package com.example.backend.dto;

import java.time.LocalDateTime;
import java.util.List;

public class DepartmentDTO {

    private Long departmentId;
    private String departmentName;
    private String description;
    private String color;
    private Long companyId;
    private String companyName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    // Manager info
    private Long managerId;
    private String managerName;
    private String managerEmail;
    
    private List<TeamDTO> teams;
    private List<UserDTO> users;
    private List<ProjectDTO> projects;
    private List<JobGroupDTO> jobGroups;
    
    // Constructor không tham số
    public DepartmentDTO() {
    }

    public DepartmentDTO(Long departmentId, String departmentName, String description, String color, Long companyId, String companyName, LocalDateTime createdAt, LocalDateTime updatedAt, List<TeamDTO> teams, List<UserDTO> users, List<ProjectDTO> projects, List<JobGroupDTO> jobGroups) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.description = description;
        this.color = color;
        this.companyId = companyId;
        this.companyName = companyName;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.teams = teams;
        this.users = users;
        this.projects = projects;
        this.jobGroups = jobGroups;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public DepartmentDTO setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
        return this;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public DepartmentDTO setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public DepartmentDTO setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getColor() {
        return color;
    }

    public DepartmentDTO setColor(String color) {
        this.color = color;
        return this;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public DepartmentDTO setCompanyId(Long companyId) {
        this.companyId = companyId;
        return this;
    }

    public String getCompanyName() {
        return companyName;
    }

    public DepartmentDTO setCompanyName(String companyName) {
        this.companyName = companyName;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public DepartmentDTO setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public DepartmentDTO setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Long getManagerId() {
        return managerId;
    }

    public DepartmentDTO setManagerId(Long managerId) {
        this.managerId = managerId;
        return this;
    }

    public String getManagerName() {
        return managerName;
    }

    public DepartmentDTO setManagerName(String managerName) {
        this.managerName = managerName;
        return this;
    }

    public String getManagerEmail() {
        return managerEmail;
    }

    public DepartmentDTO setManagerEmail(String managerEmail) {
        this.managerEmail = managerEmail;
        return this;
    }

    public List<TeamDTO> getTeams() {
        return teams;
    }

    public DepartmentDTO setTeams(List<TeamDTO> teams) {
        this.teams = teams;
        return this;
    }

    public List<UserDTO> getUsers() {
        return users;
    }

    public DepartmentDTO setUsers(List<UserDTO> users) {
        this.users = users;
        return this;
    }
    
    public List<ProjectDTO> getProjects() {
        return projects;
    }
    
    public DepartmentDTO setProjects(List<ProjectDTO> projects) {
        this.projects = projects;
        return this;
    }
    
    public List<JobGroupDTO> getJobGroups() {
        return jobGroups;
    }
    
    public DepartmentDTO setJobGroups(List<JobGroupDTO> jobGroups) {
        this.jobGroups = jobGroups;
        return this;
    }
}