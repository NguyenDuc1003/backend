package com.example.backend.dto;

import java.time.LocalDateTime;
import com.example.backend.entity.Team;

public class UserTeamDTO {

    private Long id;
    private Long userId;
    private UserDTO user;
    private Long teamId;
    private String teamName;
    private LocalDateTime joinedAt;
    private String status; // ACTIVE, INACTIVE
    private String roleInTeam; // MEMBER, LEADER, CAPTAIN
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructor không tham số
    public UserTeamDTO() {}

    public UserTeamDTO(Long id, Long userId, UserDTO user, Long teamId, String teamName,
            LocalDateTime joinedAt, String status, String roleInTeam, LocalDateTime createdAt,
            LocalDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.user = user;
        this.teamId = teamId;
        this.teamName = teamName;
        this.joinedAt = joinedAt;
        this.status = status;
        this.roleInTeam = roleInTeam;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() {
        return id;
    }

    public UserTeamDTO setId(Long id) {
        this.id = id;
        return this;
    }

    public Long getUserId() {
        return userId;
    }

    public UserTeamDTO setUserId(Long userId) {
        this.userId = userId;
        return this;
    }

    public UserDTO getUser() {
        return user;
    }

    public UserTeamDTO setUser(UserDTO user) {
        this.user = user;
        return this;
    }

    public Long getTeamId() {
        return teamId;
    }

    public UserTeamDTO setTeamId(Long teamId) {
        this.teamId = teamId;
        return this;
    }

    public String getTeamName() {
        return teamName;
    }

    public UserTeamDTO setTeamName(String teamName) {
        this.teamName = teamName;
        return this;
    }

    public LocalDateTime getJoinedAt() {
        return joinedAt;
    }

    public UserTeamDTO setJoinedAt(LocalDateTime joinedAt) {
        this.joinedAt = joinedAt;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public UserTeamDTO setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getRoleInTeam() {
        return roleInTeam;
    }

    public UserTeamDTO setRoleInTeam(String roleInTeam) {
        this.roleInTeam = roleInTeam;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public UserTeamDTO setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public UserTeamDTO setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
}
