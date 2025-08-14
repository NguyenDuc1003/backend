package com.example.backend.controller;

import com.example.backend.dto.DepartmentDTO;
import com.example.backend.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<DepartmentDTO>creacteDepartment(@RequestBody DepartmentDTO departmentDTO){
        DepartmentDTO createdDepartment = departmentService.createDepartment(departmentDTO);
        return ResponseEntity.ok(createdDepartment);
    }
    @PutMapping("/{departmentId}")
    public ResponseEntity<DepartmentDTO>updateDepartment(@PathVariable Long departmentId, @RequestBody DepartmentDTO departmentDTO){
        DepartmentDTO updatedDepartment = departmentService.updateDepartment(departmentId ,departmentDTO);
        return ResponseEntity.ok(updatedDepartment);
    }
    @DeleteMapping("/{departmentId}")
    public ResponseEntity<Void>deleteDepartment(@PathVariable Long departmentId){
        departmentService.deleteDepartment(departmentId);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{departmentId}/details")
    public ResponseEntity<DepartmentDTO>getDepartmentDetails(@PathVariable Long departmentId){
        DepartmentDTO departmentDetails = departmentService.getDepartmentDetails(departmentId);
        return ResponseEntity.ok(departmentDetails);
    }
    @GetMapping
    public ResponseEntity<List<DepartmentDTO>>getAllDepartments(){
        List<DepartmentDTO> getallDepartment = departmentService.getAllDepartments();
        return ResponseEntity.ok(getallDepartment);
    }
    @GetMapping("/{departmentId}")
    public ResponseEntity<DepartmentDTO>getDepartmentById(@PathVariable Long departmentId){
        DepartmentDTO department = departmentService.getDepartmentById(departmentId);
        if (department == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(department);
    }
}
