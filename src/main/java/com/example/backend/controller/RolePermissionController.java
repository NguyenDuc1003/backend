package com.example.backend.controller;

import com.example.backend.dto.RolePermissionDTO;
import com.example.backend.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/role-permissions")

public class RolePermissionController {

    @Autowired
    private RoleService roleService;

    @GetMapping
    public ResponseEntity<List<RolePermissionDTO>> getAllRolePermissions() {
        List<RolePermissionDTO> list = roleService.getAllRolePermissions();
        return ResponseEntity.ok(list);
    }
}
