package com.example.backend.serviceimpl;

import com.example.backend.dto.PermissionDTO;
import com.example.backend.dto.RolePermissionDTO;
import com.example.backend.entity.AppModule;
import com.example.backend.entity.Permission;
import com.example.backend.entity.Role;
import com.example.backend.entity.RolePermission;
import com.example.backend.repository.AppModuleRepository;
import com.example.backend.repository.PermissionRepository;
import com.example.backend.repository.RolePermissionRepository;
import com.example.backend.repository.RoleRepository;
import com.example.backend.service.PermissionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PermissionServiceImpl implements PermissionService {

    @Autowired
    private PermissionRepository permissionRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private RolePermissionRepository rolePermissionRepository;

    @Autowired
    private AppModuleRepository appModuleRepository;

    @Override
    public PermissionDTO createPermission(PermissionDTO permissionDTO) {
        AppModule module = appModuleRepository.findById(permissionDTO.getModuleId())
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy module với ID: " + permissionDTO.getModuleId()));

        Permission permission = new Permission();
        permission.setCode(permissionDTO.getCode());
        permission.setDescription(permissionDTO.getDescription());
        permission.setType(permissionDTO.getType()); // Thêm type
        permission.setModule(module);

        Permission savedPermission = permissionRepository.save(permission);

        return new PermissionDTO(
                savedPermission.getId(),
                savedPermission.getCode(),
                savedPermission.getDescription(),
                savedPermission.getModule().getId(),
                savedPermission.getType(),
                savedPermission.getModule().getName() // Trả về tên module
        );
    }

    @Override
    public List<PermissionDTO> getAllPermissions() {
        return permissionRepository.findAll().stream()
                .map(permission -> new PermissionDTO(
                        permission.getId(),
                        permission.getCode(),
                        permission.getDescription(),
                        permission.getModule().getId(),
                        permission.getType(), // thêm type
                        permission.getModule().getName() // trả về tên module
                ))
                .collect(Collectors.toList());
    }

    @Override
    public PermissionDTO getPermissionById(Long id) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với ID: " + id));

        return new PermissionDTO(
                permission.getId(),
                permission.getCode(),
                permission.getDescription(),
                permission.getModule().getId(),
                permission.getType(), // thêm type
                permission.getModule().getName() // trả về tên module
        );
    }

    @Override
    public PermissionDTO updatePermission(Long id, PermissionDTO permissionDTO) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với ID: " + id));

        AppModule module = appModuleRepository.findById(permissionDTO.getModuleId())
                .orElseThrow(() -> new RuntimeException(
                        "Không tìm thấy module với ID: " + permissionDTO.getModuleId()));

        permission.setCode(permissionDTO.getCode());
        permission.setDescription(permissionDTO.getDescription());
        permission.setType(permissionDTO.getType()); // cập nhật type
        permission.setModule(module);

        Permission updatedPermission = permissionRepository.save(permission);

        return new PermissionDTO(
                updatedPermission.getId(),
                updatedPermission.getCode(),
                updatedPermission.getDescription(),
                updatedPermission.getModule().getId(),
                updatedPermission.getType(), // trả về type
                updatedPermission.getModule().getName() // trả về tên module
        );
    }

    @Override
    public void deletePermission(Long id) {
        Permission permission = permissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với ID: " + id));
        permissionRepository.delete(permission);
    }

    @Override
    @Transactional
    public void assignPermissionsToRole(Long roleId, List<Long> permissionIds) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vai trò với ID: " + roleId));

        for (Long permissionId : permissionIds) {
            Permission permission = permissionRepository.findById(permissionId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với ID: " + permissionId));

            RolePermission rolePermission = new RolePermission();
            rolePermission.setRole(role);
            rolePermission.setPermission(permission);
            rolePermissionRepository.save(rolePermission);
        }
    }

    @Override
    @Transactional
    public void removePermissionFromRole(Long roleId, Long permissionId) {
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vai trò với ID: " + roleId));

        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy quyền với ID: " + permissionId));

        rolePermissionRepository.findAll().stream()
                .filter(rp -> rp.getRole().getId().equals(roleId)
                        && rp.getPermission().getId().equals(permissionId))
                .forEach(rolePermissionRepository::delete);
    }

}
