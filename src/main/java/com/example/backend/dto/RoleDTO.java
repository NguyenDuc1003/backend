package com.example.backend.dto;
public class RoleDTO {
    private Long id;
    private String name;
    private int userCount;
    private int permissionCount;
    private String status;

    public RoleDTO() {}

    public RoleDTO(Long id, String name, int userCount, int permissionCount, String status) {
        this.id = id;
        this.name = name;
        this.userCount = userCount;
        this.permissionCount = permissionCount;
        this.status = status;
    }

    // Getters and setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getUserCount() {
        return userCount;
    }

    public int getPermissionCount() {
        return permissionCount;
    }

    public String getStatus() {
        return status;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUserCount(int userCount) {
        this.userCount = userCount;
    }

    public void setPermissionCount(int permissionCount) {
        this.permissionCount = permissionCount;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}