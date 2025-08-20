package com.example.backend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class JobDTO {
    private Long jobId;
    private String jobName;
    private String title;
    
    private String description;
    private String status;
    private String priority;
    private LocalDate dueDate;
    private LocalDate startDate;
    private LocalDate createdDate;
    private LocalDate updatedDate;
    private LocalDateTime estimatedHours;
    private LocalDateTime actualHours;
    private BigDecimal position;
    private Long jobGroupId;
    private String jobGroupName;
    private Long assigneeId;
    private String assigneeName;
    private Long projectId;
    private String projectName;
    private List<Long> jobTimeLineIds;
    private List<Long> jobUserIds;

    // Constructors
    public JobDTO() {}

    public JobDTO(Long jobId, String jobName, String title, String description, String status, String priority,
                  LocalDate dueDate, LocalDate startDate, LocalDate createdDate, LocalDate updatedDate,
                  LocalDateTime estimatedHours, LocalDateTime actualHours, BigDecimal position,
                  Long jobGroupId, String jobGroupName, Long assigneeId, String assigneeName,
                  Long projectId, String projectName) {
        this.jobId = jobId;
        this.jobName = jobName;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
        this.dueDate = dueDate;
        this.startDate = startDate;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.estimatedHours = estimatedHours;
        this.actualHours = actualHours;
        this.position = position;
        this.jobGroupId = jobGroupId;
        this.jobGroupName = jobGroupName;
        this.assigneeId = assigneeId;
        this.assigneeName = assigneeName;
        this.projectId = projectId;
        this.projectName = projectName;
    }

    // Getters and Setters
    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getJobName() {
        return jobName;
    }

    public void setJobName(String jobName) {
        this.jobName = jobName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }

    public void setUpdatedDate(LocalDate updatedDate) {
        this.updatedDate = updatedDate;
    }

    public LocalDateTime getEstimatedHours() {
        return estimatedHours;
    }

    public void setEstimatedHours(LocalDateTime estimatedHours) {
        this.estimatedHours = estimatedHours;
    }

    public LocalDateTime getActualHours() {
        return actualHours;
    }

    public void setActualHours(LocalDateTime actualHours) {
        this.actualHours = actualHours;
    }

    public BigDecimal getPosition() {
        return position;
    }

    public void setPosition(BigDecimal position) {
        this.position = position;
    }

    public Long getJobGroupId() {
        return jobGroupId;
    }

    public void setJobGroupId(Long jobGroupId) {
        this.jobGroupId = jobGroupId;
    }

    public String getJobGroupName() {
        return jobGroupName;
    }

    public void setJobGroupName(String jobGroupName) {
        this.jobGroupName = jobGroupName;
    }

    public Long getAssigneeId() {
        return assigneeId;
    }

    public void setAssigneeId(Long assigneeId) {
        this.assigneeId = assigneeId;
    }

    public String getAssigneeName() {
        return assigneeName;
    }

    public void setAssigneeName(String assigneeName) {
        this.assigneeName = assigneeName;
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

    public List<Long> getJobTimeLineIds() {
        return jobTimeLineIds;
    }

    public void setJobTimeLineIds(List<Long> jobTimeLineIds) {
        this.jobTimeLineIds = jobTimeLineIds;
    }

    public List<Long> getJobUserIds() {
        return jobUserIds;
    }

    public void setJobUserIds(List<Long> jobUserIds) {
        this.jobUserIds = jobUserIds;
    }
}
