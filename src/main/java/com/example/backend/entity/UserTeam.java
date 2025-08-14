package com.example.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "user_team",
        uniqueConstraints = @UniqueConstraint(columnNames = {"userId", "teamId"})
)
public class UserTeam {
    
    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "userId", referencedColumnName = "id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "teamId", referencedColumnName = "teamId")
    private Team team;
    
    @Column(name = "joined_at")
    private LocalDateTime joinedAt;
    
    @Column(name = "status")
    private String status; // ACTIVE, INACTIVE
    
    @Column(name = "role_in_team")
    private String roleInTeam; // MEMBER, LEADER, CAPTAIN
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // ===== Constructors =====
    public UserTeam() {
        super();
    }

    public UserTeam(Long id, User user, Team team, LocalDateTime joinedAt,
                    String status, String roleInTeam, LocalDateTime createdAt,
                    LocalDateTime updatedAt) {
        super();
        this.id = id;
        this.user = user;
        this.team = team;
        this.joinedAt = joinedAt;
        this.status = status;
        this.roleInTeam = roleInTeam;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // ===== Getters and Setters =====
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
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

    public String getRoleInTeam() {
        return roleInTeam;
    }

    public void setRoleInTeam(String roleInTeam) {
        this.roleInTeam = roleInTeam;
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
}
