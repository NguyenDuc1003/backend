package com.example.backend.mapper;

import com.example.backend.dto.AppModuleDTO;
import com.example.backend.entity.AppModule;

public class AppModuleMapper {

    public static AppModuleDTO toDto(AppModule module) {
        int permissionCount = module.getPermissions() != null ? module.getPermissions().size() : 0;

        int roleCount = 0;
        if (module.getPermissions() != null) {
            roleCount = module.getPermissions().stream()
                    .flatMap(p -> p.getRolePermissions().stream())
                    .map(rp -> rp.getRole())
                    .distinct()
                    .toList()
                    .size();
        }

        return new AppModuleDTO(
                module.getId(),
                module.getName(),
                permissionCount,
                roleCount
        );
    }
}
