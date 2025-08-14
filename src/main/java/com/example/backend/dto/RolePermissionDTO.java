package com.example.backend.dto;

import java.util.*;

public class RolePermissionDTO {
    private Long roleId;
    private List<Long> permissionIds;

    // Getters và Setters
    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public List<Long> getPermissionIds() {
        return permissionIds;
    }

    public void setPermissionIds(List<Long> permissionIds) {
        this.permissionIds = permissionIds;
    }
}
