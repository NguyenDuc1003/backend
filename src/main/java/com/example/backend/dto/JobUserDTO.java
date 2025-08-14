package com.example.backend.dto;

import java.time.LocalDateTime;

public class JobUserDTO {
    private Long id;
    private String role;
    private LocalDateTime joinedAt;
    
    // Foreign key references
    private Long jobId;
    private String jobTitle;
    private Long userId;
    private String userName;
    private String userFullName;

    // Constructors
    public JobUserDTO() {}

    public JobUserDTO(Long id, String role, LocalDateTime joinedAt, Long jobId, String jobTitle,
                      Long userId, String userName, String userFullName) {
        this.id = id;
        this.role = role;
        this.joinedAt = joinedAt;
        this.jobId = jobId;
        this.jobTitle = jobTitle;
        this.userId = userId;
        this.userName = userName;
        this.userFullName = userFullName;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
    }

    public Long getJobId() {
        return jobId;
    }

    public void setJobId(Long jobId) {
        this.jobId = jobId;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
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

    public String getUserFullName() {
        return userFullName;
    }

    public void setUserFullName(String userFullName) {
        this.userFullName = userFullName;
    }
}
