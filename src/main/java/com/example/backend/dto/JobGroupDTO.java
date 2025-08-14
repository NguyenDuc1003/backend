package com.example.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class JobGroupDTO {
    private Long id;
    private String jobGroupName;
    private String description;
    private BigDecimal position;
    private String isCollapsed;
    private LocalDateTime createdDate;
    private LocalDateTime updatedDate;
    
    // Foreign key references
    private Long companyId;
    private String companyName;
    private Long projectId;
    private String projectName;
    private Long departmentId;
    private String departmentName;
    private Long teamId;
    private String teamName;
    private Long userId;
    private String userName;
    
    // Collections
    private List<JobDTO> jobs;

    // Constructors
    public JobGroupDTO() {}

    public JobGroupDTO(Long id, String jobGroupName, String description, BigDecimal position,
                       String isCollapsed, LocalDateTime createdDate, LocalDateTime updatedDate,
                       Long companyId, String companyName, Long projectId, String projectName,
                       Long departmentId, String departmentName, Long teamId, String teamName,
                       Long userId, String userName) {
        this.id = id;
        this.jobGroupName = jobGroupName;
        this.description = description;
        this.position = position;
        this.isCollapsed = isCollapsed;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.companyId = companyId;
        this.companyName = companyName;
        this.projectId = projectId;
        this.projectName = projectName;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.teamId = teamId;
        this.teamName = teamName;
        this.userId = userId;
        this.userName = userName;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getJobGroupName() {
        return jobGroupName;
    }

    public void setJobGroupName(String jobGroupName) {
        this.jobGroupName = jobGroupName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPosition() {
        return position;
    }

    public void setPosition(BigDecimal position) {
        this.position = position;
    }

    public String getIsCollapsed() {
        return isCollapsed;
    }

    public void setIsCollapsed(String isCollapsed) {
        this.isCollapsed = isCollapsed;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDateTime getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDateTime updatedDate) {
        this.updatedDate = updatedDate;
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

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public List<JobDTO> getJobs() {
        return jobs;
    }

    public void setJobs(List<JobDTO> jobs) {
        this.jobs = jobs;
    }
}
