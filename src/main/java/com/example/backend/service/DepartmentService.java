package com.example.backend.service;

import com.example.backend.dto.DepartmentDTO;
import com.example.backend.entity.Department;

import java.util.List;

public interface DepartmentService {
    DepartmentDTO createDepartment(DepartmentDTO departmentDTO);
    DepartmentDTO updateDepartment(Long departmentId, DepartmentDTO departmentDTO);
    void deleteDepartment(Long departmentId);
    DepartmentDTO getDepartmentById(Long departmentId);
    List<DepartmentDTO> getAllDepartments();
    DepartmentDTO getDepartmentDetails(Long departmentId);
}
