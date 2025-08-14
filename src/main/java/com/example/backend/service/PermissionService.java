package com.example.backend.service;

import com.example.backend.dto.PermissionDTO;
import com.example.backend.dto.RolePermissionDTO;

import java.util.List;

public interface PermissionService {
    PermissionDTO createPermission(PermissionDTO permissionDTO);

    List<PermissionDTO> getAllPermissions();

    PermissionDTO getPermissionById(Long id);

    PermissionDTO updatePermission(Long id, PermissionDTO permissionDTO);

    void deletePermission(Long id);

    void assignPermissionsToRole(Long roleId, List<Long> permissionIds);

    void removePermissionFromRole(Long roleId, Long permissionId);

}
