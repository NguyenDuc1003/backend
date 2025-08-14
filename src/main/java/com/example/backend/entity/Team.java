package com.example.backend.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "teams")
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long teamId;

    @Column(name = "team_name", nullable = false, unique = true)
    private String teamName;

    private String description;

    private String color;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @ManyToOne
    @JoinColumn(name = "team_leader_id")
    private User teamLeader; // Team leader

    @OneToMany(mappedBy = "team", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<UserTeam> userTeam = new ArrayList<>();

    @OneToMany(mappedBy = "team", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<ProjectTeam> projectTeams = new ArrayList<>();
    
    @OneToMany(mappedBy = "team", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<JobGroup> jobGroups = new ArrayList<>();
    
    public Team() {}

    public Team(Long teamId, String teamName, String description, String color,
            LocalDateTime createdAt, LocalDateTime updatedAt, Department department,
            List<UserTeam> userTeam , List<ProjectTeam> projectTeams) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.description = description;
        this.color = color;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.department = department;
        this.userTeam = userTeam;
        this.projectTeams = projectTeams;
    }

    public Long getTeamId() {
        return teamId;
    }

    public Team setTeamId(Long teamId) {
        this.teamId = teamId;
        return this;
    }

    public String getTeamName() {
        return teamName;
    }

    public Team setTeamName(String teamName) {
        this.teamName = teamName;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public Team setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getColor() {
        return color;
    }

    public Team setColor(String color) {
        this.color = color;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public Team setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public Team setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public Department getDepartment() {
        return department;
    }

    public Team setDepartment(Department department) {
        this.department = department;
        return this;
    }

    public User getTeamLeader() {
        return teamLeader;
    }

    public Team setTeamLeader(User teamLeader) {
        this.teamLeader = teamLeader;
        return this;
    }

    public List<UserTeam> getUserTeam() {
        return userTeam;
    }

    public Team setUserTeam(List<UserTeam> userTeam) {
        this.userTeam = userTeam;
        return this;
    }

    public List<ProjectTeam> getProjectTeams() {
        return projectTeams;
    }
    
    public Team setProjectTeams(List<ProjectTeam> projectTeams) {
        this.projectTeams = projectTeams;
        return this;
    }
}
