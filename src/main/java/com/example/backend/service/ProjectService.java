package com.example.backend.service;

import java.util.List;

import com.example.backend.dto.ProjectDTO;

public interface ProjectService {

    ProjectDTO createProject(ProjectDTO projectDTO);
    ProjectDTO updateProject(Long projectId , ProjectDTO projectDTO);
    void deleteProject(Long projectId);
    ProjectDTO getProjectById(Long projectId);
    List<ProjectDTO> getAllProjects();
    ProjectDTO getProjectDetails(Long projectId);
    
}
