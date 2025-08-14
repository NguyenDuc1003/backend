package com.example.backend.dto;

import java.time.LocalDateTime;
import java.util.List;

public class TeamDTO {

    private Long teamId;
    private String teamName;
    private String description;
    private String color;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    private Long teamLeaderId;
    private String teamLeaderName;
    private String teamLeaderEmail;
    
    private Long departmentId;
    private String departmentName;
    
    private List<UserTeamDTO> userTeam;
    private List<ProjectTeamDTO> projectTeams;
    private List<JobGroupDTO> jobGroups;
    
    public TeamDTO() {
    }

    public TeamDTO(Long teamId, String teamName, String description, String color, LocalDateTime createdAt, LocalDateTime updatedAt, List<UserTeamDTO> userTeam) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.description = description;
        this.color = color;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.userTeam = userTeam;
    }

    public Long getTeamId() {
        return teamId;
    }

    public TeamDTO setTeamId(Long teamId) {
        this.teamId = teamId;
        return this;
    }

    public String getTeamName() {
        return teamName;
    }

    public TeamDTO setTeamName(String teamName) {
        this.teamName = teamName;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public TeamDTO setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getColor() {
        return color;
    }

    public TeamDTO setColor(String color) {
        this.color = color;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public TeamDTO setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public TeamDTO setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Long getTeamLeaderId() {
        return teamLeaderId;
    }

    public TeamDTO setTeamLeaderId(Long teamLeaderId) {
        this.teamLeaderId = teamLeaderId;
        return this;
    }

    public String getTeamLeaderName() {
        return teamLeaderName;
    }

    public TeamDTO setTeamLeaderName(String teamLeaderName) {
        this.teamLeaderName = teamLeaderName;
        return this;
    }

    public String getTeamLeaderEmail() {
        return teamLeaderEmail;
    }

    public TeamDTO setTeamLeaderEmail(String teamLeaderEmail) {
        this.teamLeaderEmail = teamLeaderEmail;
        return this;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public TeamDTO setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
        return this;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public TeamDTO setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
        return this;
    }

    public List<UserTeamDTO> getUserTeam() {
        return userTeam;
    }

    public TeamDTO setUserTeam(List<UserTeamDTO> userTeam) {
        this.userTeam = userTeam;
        return this;
    }
    
    public List<ProjectTeamDTO> getProjectTeams() {
        return projectTeams;
    }
    
    public TeamDTO setProjectTeams(List<ProjectTeamDTO> projectTeams) {
        this.projectTeams = projectTeams;
        return this;
    }
    
    public List<JobGroupDTO> getJobGroups() {
        return jobGroups;
    }
    
    public TeamDTO setJobGroups(List<JobGroupDTO> jobGroups) {
        this.jobGroups = jobGroups;
        return this;
    }
}