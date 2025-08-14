package com.example.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dto.ProjectDTO;
import com.example.backend.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class projectController {
    @Autowired
    private ProjectService projectService;

    @PostMapping
    public ResponseEntity<ProjectDTO>createProject(@RequestBody ProjectDTO projectDTO){
        ProjectDTO createdProject = projectService.createProject(projectDTO);
        return ResponseEntity.ok(createdProject);
    }
    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectDTO>updateProject(@PathVariable Long projectId ,@RequestBody ProjectDTO projectDTO){
        ProjectDTO updateProject = projectService.updateProject(projectId, projectDTO);
        return ResponseEntity.ok(updateProject);
    }
    @DeleteMapping("/{projectId}")
    public ResponseEntity<Void>deleteProject(@PathVariable Long projectId){
        projectService.deleteProject(projectId);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{projectId}/details")
    public ResponseEntity<ProjectDTO>getProjectDetails(@PathVariable Long projectId){
        ProjectDTO projectDetails = projectService.getProjectDetails(projectId);
        return ResponseEntity.ok(projectDetails);
    }
    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectDTO>getProjectById(@PathVariable Long projectId){
        ProjectDTO project  = projectService.getProjectById(projectId);
        if (project == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(project);
    }
    @GetMapping
    public ResponseEntity<List<ProjectDTO>>getAllProjects(){
        List<ProjectDTO> allProject = projectService.getAllProjects();
        return ResponseEntity.ok(allProject);
    }
}
