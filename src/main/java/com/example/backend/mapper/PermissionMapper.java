package com.example.backend.mapper;

import com.example.backend.dto.PermissionDTO;
import com.example.backend.entity.Permission;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    PermissionDTO toDTO(Permission entity);
}