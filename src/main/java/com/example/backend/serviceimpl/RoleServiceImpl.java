package com.example.backend.serviceimpl;

import com.example.backend.dto.RoleDTO;
import com.example.backend.dto.RolePermissionDTO;
import com.example.backend.entity.Role;
import com.example.backend.entity.User;
import com.example.backend.entity.User_Role;
import com.example.backend.mapper.RoleMapper;
import com.example.backend.repository.RolePermissionRepository;
import com.example.backend.repository.RoleRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.repository.UserRoleRepository;
import com.example.backend.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RolePermissionRepository rolePermissionRepository;
    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    @Autowired
    private RoleMapper roleMapper;  // Inject MapStruct Mapper

    @Override
    public RoleDTO createRole(RoleDTO roleDTO) {
        // Map DTO sang Entity
        Role role = roleMapper.toEntity(roleDTO);
        Role savedRole = roleRepository.save(role);
        // Map Entity sang DTO (đầy đủ fields)
        return roleMapper.toDto(savedRole);
    }

    @Override
    public List<RoleDTO> getAllRoles() {
        return roleRepository.findAllWithRelations().stream()
                .map(roleMapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public RoleDTO getRoleById(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vai trò với ID: " + id));
        return roleMapper.toDto(role);
    }

    @Override
    public RoleDTO updateRole(Long id, RoleDTO roleDTO) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vai trò với ID: " + id));
        // Update các trường có thể cập nhật
        role.setName(roleDTO.getName());
        // Nếu có các trường khác, bạn cũng set ở đây
        Role updatedRole = roleRepository.save(role);
        return roleMapper.toDto(updatedRole);
    }

    @Override
    public void deleteRole(Long id) {
        Role role = roleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy vai trò với ID: " + id));
        roleRepository.delete(role);
    }

    @Override
    public void assignRoleToUser(Long userId, Long roleId) {
        User user = userRepository.findById(userId).orElseThrow(
                () -> new RuntimeException("Không tìm thấy người dùng với ID: " + userId));
        Role role = roleRepository.findById(roleId).orElseThrow(
                () -> new RuntimeException("Không tìm thấy vai trò với ID: " + roleId));

        User_Role userRole = new User_Role();
        userRole.setUser(user);
        userRole.setRole(role);
        userRoleRepository.save(userRole);
    }

    @Override
    public void removeRoleFromUser(Long userId, Long roleId) {
        userRoleRepository.findAll().stream()
                .filter(userRole -> userRole.getUser().getId().equals(userId)
                        && userRole.getRole().getId().equals(roleId))
                .forEach(userRoleRepository::delete);
    }
    @Override
    public List<RolePermissionDTO> getAllRolePermissions() {
        // Lấy tất cả roleId duy nhất trong bảng role_permission
        List<Long> roleIds = rolePermissionRepository.findDistinctRoleIds();

        List<RolePermissionDTO> result = new ArrayList<>();

        for (Long roleId : roleIds) {
            RolePermissionDTO dto = new RolePermissionDTO();
            dto.setRoleId(roleId);

            // Lấy danh sách permissionId theo roleId
            List<Long> permissionIds = rolePermissionRepository.findPermissionIdsByRoleId(roleId);

            dto.setPermissionIds(permissionIds);
            result.add(dto);
        }
        return result;
    }
}
