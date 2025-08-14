package com.example.backend.dto;

import java.time.LocalDateTime;

public class UserDepartmentsDTO {
    
    private Long id;
    private Long userId;
    private String userName;
    private String userFullName;
    private Long departmentId;
    private String departmentName;
    private LocalDateTime joinedAt;
    private String status; // ACTIVE, INACTIVE
    private String roleInDepartment; // MEMBER, LEADER, MANAGER
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor không tham số
    public UserDepartmentsDTO() {
    }

    // Constructor đầy đủ tham số
    public UserDepartmentsDTO(Long id, Long userId, String userName, String userFullName, 
                             Long departmentId, String departmentName, LocalDateTime joinedAt, 
                             String status, String roleInDepartment, LocalDateTime createdAt, 
                             LocalDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.userName = userName;
        this.userFullName = userFullName;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
        this.joinedAt = joinedAt;
        this.status = status;
        this.roleInDepartment = roleInDepartment;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public void setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getRoleInDepartment() {
        return roleInDepartment;
    }

    public void setRoleInDepartment(String roleInDepartment) {
        this.roleInDepartment = roleInDepartment;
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

    @Override
    public String toString() {
        return "UserDepartmentsDTO{" +
                "id=" + id +
                ", userId=" + userId +
                ", userName='" + userName + '\'' +
                ", userFullName='" + userFullName + '\'' +
                ", departmentId=" + departmentId +
                ", departmentName='" + departmentName + '\'' +
                ", joinedAt=" + joinedAt +
                ", status='" + status + '\'' +
                ", roleInDepartment='" + roleInDepartment + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
