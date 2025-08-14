package com.example.backend.service;

import com.example.backend.dto.RoleDTO;
import com.example.backend.dto.RolePermissionDTO;

import java.util.List;

public interface RoleService {
    RoleDTO createRole(RoleDTO roleDTO);

    List<RoleDTO> getAllRoles();

    RoleDTO getRoleById(Long id);

    RoleDTO updateRole(Long id, RoleDTO roleDTO);

    void deleteRole(Long id);

    void assignRoleToUser(Long userId, Long roleId);

    void removeRoleFromUser(Long userId, Long roleId);
    List<RolePermissionDTO> getAllRolePermissions();
}
