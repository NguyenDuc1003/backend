package com.example.backend.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "username")
    private String userName;

    @Column(name = "password")
    private String password;

    @Column(name = "email")
    private String email;

    @Column(name = "telephone")
    private String telephone;

    private String position;
    private String bio;
    private String address;
    private String fullName;
    private String role;
    private String status;
    private String firstName;
    private String lastName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime joindate;
    private LocalDateTime lastLogin;

    @Column(name = "avatar")
    private String avatar;

    @OneToMany(mappedBy = "user", fetch = FetchType.EAGER)
    private Set<User_Role> userRole;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<UserTeam> userTeam = new ArrayList<>();
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Project_user> projectUser = new ArrayList<>();
    
    @OneToMany(mappedBy = "assignee", fetch = FetchType.LAZY)
    private List<Job> assignedJobs = new ArrayList<>();
    
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<JobGroup> jobGroups = new ArrayList<>();
    
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<JobUser> jobUsers = new ArrayList<>();
    
    public User() {}

    public User(Long id, String userName, String password, String email, String telephone,
                Set<User_Role> userRole, String avatar) {
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.telephone = telephone;
        this.avatar = avatar;
        this.userRole = userRole;
    }


    public User(Long id, String userName, String password, String email, String telephone, String position,
                String bio, String address, String fullName, String role, String status,
                String firstName, String lastName, LocalDateTime createdAt, LocalDateTime updatedAt,
                LocalDateTime joindate, LocalDateTime lastLogin, String avatar, Set<User_Role> userRole) {
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.email = email;
        this.telephone = telephone;
        this.position = position;
        this.bio = bio;
        this.address = address;
        this.fullName = fullName;
        this.role = role;
        this.status = status;
        this.firstName = firstName;
        this.lastName = lastName;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.joindate = joindate;
        this.lastLogin = lastLogin;
        this.avatar = avatar;
        this.userRole = userRole;
    }

    // Getter and Setter methods

    public Set<User_Role> getUserRole() {
        return userRole;
    }

    public void setUserRole(Set<User_Role> userRole) {
        this.userRole = userRole;
    }

    public Long getId() {
        return id;
    }

    public User setId(Long id) {
        this.id = id;
        return this;
    }

    public String getUserName() {
        return userName;
    }

    public User setUserName(String userName) {
        this.userName = userName;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public User setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public User setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getTelephone() {
        return telephone;
    }

    public User setTelephone(String telephone) {
        this.telephone = telephone;
        return this;
    }

    public String getAvatar() {
        return avatar;
    }

    public User setAvatar(String avatar) {
        this.avatar = avatar;
        return this;
    }

    public String getPosition() {
        return position;
    }

    public User setPosition(String position) {
        this.position = position;
        return this;
    }

    public String getBio() {
        return bio;
    }

    public User setBio(String bio) {
        this.bio = bio;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public User setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getFullName() {
        return fullName;
    }

    public User setFullName(String fullName) {
        this.fullName = fullName;
        return this;
    }

    public String getRole() {
        return role;
    }

    public User setRole(String role) {
        this.role = role;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public User setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public User setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public String getLastName() {
        return lastName;
    }

    public User setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public User setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public User setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public LocalDateTime getJoindate() {
        return joindate;
    }

    public User setJoindate(LocalDateTime joindate) {
        this.joindate = joindate;
        return this;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public User setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
        return this;
    }

    public Department getDepartment() {
        return department;
    }

    public User setDepartment(Department department) {
        this.department = department;
        return this;
    }

    public List<UserTeam> getUserTeam() {
        return userTeam;
    }

    public User setUserTeam(List<UserTeam> userTeam) {
        this.userTeam = userTeam;
        return this;
    }
    public List<Project_user> getProjectUser() {
        return projectUser;
    }
    public User setProjectUser(List<Project_user> projectUser) {
        this.projectUser = projectUser;
        return this;
    }
}

