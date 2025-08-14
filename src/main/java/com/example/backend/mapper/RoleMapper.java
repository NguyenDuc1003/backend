package com.example.backend.mapper;

import com.example.backend.dto.RoleDTO;
import com.example.backend.entity.Role;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(target = "userCount", expression = "java(role.getUserRole() != null ? role.getUserRole().size() : 0)")
    @Mapping(target = "permissionCount", expression = "java(role.getRolePermissions() != null ? role.getRolePermissions().size() : 0)")
    RoleDTO toDto(Role role);

    @InheritInverseConfiguration
    @Mapping(target = "userRole", ignore = true)
    @Mapping(target = "rolePermissions", ignore = true)
    Role toEntity(RoleDTO roleDTO);
}
