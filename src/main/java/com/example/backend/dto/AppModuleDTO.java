package com.example.backend.dto;

public class AppModuleDTO {
    private Long id;
    private String name;
    private int permissionCount;
    private int roleCount;

    public AppModuleDTO() {}

    public AppModuleDTO(Long id, String name, int permissionCount, int roleCount) {
        this.id = id;
        this.name = name;
        this.permissionCount = permissionCount;
        this.roleCount = roleCount;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPermissionCount() {
        return permissionCount;
    }

    public int getRoleCount() {
        return roleCount;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPermissionCount(int permissionCount) {
        this.permissionCount = permissionCount;
    }

    public void setRoleCount(int roleCount) {
        this.roleCount = roleCount;
    }
}
