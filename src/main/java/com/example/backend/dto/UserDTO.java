package com.example.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;
import com.example.backend.entity.User;

public class UserDTO {
    private Long id;

    @NotBlank(message = "Username không được để trống")
    private String userName;

    private String email;

    @Size(min = 6, message = "Mật khẩu phải ít nhất 6 ký tự")
    private String password;

    private String avatar; // trường avatar đường dẫn ảnh

    @NotNull(message = "Phải chọn vai trò")
    private Long roleId;
    private String roleName;

    private List<PermissionDTO> permissions; // Thêm danh sách permissions

    // Bổ sung các trường từ User entity
    private String telephone;
    private String position;
    private String bio;
    private String address;
    private String fullName;
    private String status;
    private String firstName;
    private String lastName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private LocalDateTime joindate;
    private LocalDateTime lastLogin;

    private Long departmentId;
    private String departmentName;

    // Job relationships
    private List<UserTeamDTO> userTeam;
    private List<ProjectUserDTO> projectUser;
    private List<Long> assignedJobIds;
    private List<Long> jobGroupIds;
    private List<Long> jobUserIds;

    public UserDTO() {}

    public UserDTO(String userName, String email, String password, String avatar) {
        this.userName = userName;
        this.email = email;
        this.password = password;
        this.avatar = avatar;
    }

    public void setRoleId(@NotNull(message = "Phải chọn vai trò") Long roleId) {
        this.roleId = roleId;
    }

    public void setRoleName(String roleName) {
        this.roleName = roleName;
    }

    public Long getId() {
        return id;
    }

    public UserDTO setId(Long id) {
        this.id = id;
        return this;
    }

    public String getUserName() {
        return userName;
    }

    public UserDTO setUserName(String userName) {
        this.userName = userName;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public UserDTO setEmail(String email) {
        this.email = email;
        return this;
    }

    public String getPassword() {
        return password;
    }

    public UserDTO setPassword(String password) {
        this.password = password;
        return this;
    }

    public String getAvatar() {
        return avatar;
    }

    public UserDTO setAvatar(String avatar) {
        this.avatar = avatar;
        return this;
    }

    public Long getRoleId() {
        return roleId;
    }

    public String getRoleName() {
        return roleName;
    }

    public List<PermissionDTO> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<PermissionDTO> permissions) {
        this.permissions = permissions;
    }

    public String getTelephone() {
        return telephone;
    }

    public UserDTO setTelephone(String telephone) {
        this.telephone = telephone;
        return this;
    }

    public String getPosition() {
        return position;
    }

    public UserDTO setPosition(String position) {
        this.position = position;
        return this;
    }

    public String getBio() {
        return bio;
    }

    public UserDTO setBio(String bio) {
        this.bio = bio;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public UserDTO setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getFullName() {
        return fullName;
    }

    public UserDTO setFullName(String fullName) {
        this.fullName = fullName;
        return this;
    }

    public String getStatus() {
        return status;
    }

    public UserDTO setStatus(String status) {
        this.status = status;
        return this;
    }

    public String getFirstName() {
        return firstName;
    }

    public UserDTO setFirstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    public String getLastName() {
        return lastName;
    }

    public UserDTO setLastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public UserDTO setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public UserDTO setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public LocalDateTime getJoindate() {
        return joindate;
    }

    public UserDTO setJoindate(LocalDateTime joindate) {
        this.joindate = joindate;
        return this;
    }

    public LocalDateTime getLastLogin() {
        return lastLogin;
    }

    public UserDTO setLastLogin(LocalDateTime lastLogin) {
        this.lastLogin = lastLogin;
        return this;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public UserDTO setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
        return this;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public UserDTO setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
        return this;
    }

    public List<Long> getAssignedJobIds() {
        return assignedJobIds;
    }

    public UserDTO setAssignedJobIds(List<Long> assignedJobIds) {
        this.assignedJobIds = assignedJobIds;
        return this;
    }

    public List<Long> getJobGroupIds() {
        return jobGroupIds;
    }

    public UserDTO setJobGroupIds(List<Long> jobGroupIds) {
        this.jobGroupIds = jobGroupIds;
        return this;
    }

    public List<Long> getJobUserIds() {
        return jobUserIds;
    }

    public UserDTO setJobUserIds(List<Long> jobUserIds) {
        this.jobUserIds = jobUserIds;
        return this;
    }

    public List<UserTeamDTO> getUserTeam() {
        return userTeam;
    }

    public UserDTO setUserTeam(List<UserTeamDTO> userTeam) {
        this.userTeam = userTeam;
        return this;
    }

    public List<ProjectUserDTO> getProjectUser() {
        return projectUser;
    }

    public UserDTO setProjectUser(List<ProjectUserDTO> projectUser) {
        this.projectUser = projectUser;
        return this;
    }

}
