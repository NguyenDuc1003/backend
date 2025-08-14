package com.example.backend.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.dto.ProjectDTO;
import com.example.backend.dto.ProjectTeamDTO;
import com.example.backend.dto.ProjectUserDTO;
import com.example.backend.entity.Company;
import com.example.backend.entity.Department;
import com.example.backend.entity.Project;
import com.example.backend.entity.ProjectTeam;
import com.example.backend.entity.Project_user;
import com.example.backend.entity.Team;
import com.example.backend.entity.User;
import com.example.backend.mapper.ProjectMapper;
import com.example.backend.repository.CompanyRepository;
import com.example.backend.repository.DepartmentRepository;
import com.example.backend.repository.ProjectRepository;
import com.example.backend.repository.TeamRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.ProjectService;

@Service

public class ProjectServiceImpl implements ProjectService{

    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private ProjectMapper projectMapper;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private CompanyRepository companyRepository;
    @Override
    public ProjectDTO createProject(ProjectDTO projectDTO) {
        if(projectRepository.existsByProjectName(projectDTO.getProjectName())) {
            throw new RuntimeException("Project already exists with name: " + projectDTO.getProjectName());
        }
        Department department = null;
        if (projectDTO.getDepartmentId() != null) {
            department = departmentRepository.findById(projectDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + projectDTO.getDepartmentId()));
        }
        Company company = null;
        if (projectDTO.getCompanyId() != null) {
            company = companyRepository.findById(projectDTO.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found with id: " + projectDTO.getCompanyId()));
        }
        Project project = projectMapper.toEntity(projectDTO);
        project.setDepartment(department);
        project.setCompany(company);
        project.setCreatedAt(LocalDate.now());
        project.setUpdatedAt(LocalDate.now());
        List<ProjectTeam> projectTeams = new ArrayList<>();
        for(ProjectTeamDTO projectTeamDTO : projectDTO.getProjectTeams()){
            Team team = teamRepository.findById(projectTeamDTO.getTeamId())
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + projectTeamDTO.getTeamId()));
                ProjectTeam projectTeam = new ProjectTeam();
                projectTeam.setProject(project);
                projectTeam.setTeam(team);
                projectTeam.setCreatedAt(LocalDateTime.now());
                projectTeam.setAssignedAt(LocalDateTime.now());
                projectTeam.setUpdatedAt(LocalDateTime.now());
                projectTeams.add(projectTeam);
        }
        project.setProjectTeams(projectTeams);
       List<Project_user> project_users = new ArrayList<>();
        for(ProjectUserDTO projectUserDTO : projectDTO.getProjectUsers()){
            User user = userRepository.findById(projectUserDTO.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + projectUserDTO.getUserId()));
            Project_user project_user = new Project_user();
            project_user.setProject(project);
            project_user.setUser(user);
            project_user.setCreatedAt(LocalDateTime.now());
            project_user.setJoinedAt(LocalDateTime.now());
            project_user.setRole("member");
            project_user.setStatus("Active");
            project_users.add(project_user);
        }
        project.setProjectUsers(project_users);
        Project savedProject = projectRepository.save(project);
        return projectMapper.toDTO(savedProject);
    }

    @Override
    public ProjectDTO updateProject(Long projectId, ProjectDTO projectDTO) {
        Project existingProject = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));
                projectMapper.updateEntityFromDTO(projectDTO, existingProject);
                if(projectDTO.getDepartmentId() != null) {
                    Department department = departmentRepository.findById(projectDTO.getDepartmentId())
                        .orElseThrow(() -> new RuntimeException("Department not found with id: " + projectDTO.getDepartmentId()));
                    existingProject.setDepartment(department);
                }
                Project updateProject = projectRepository.save(existingProject);
                return projectMapper.toDTO(updateProject);

    }

    @Override
    public void deleteProject(Long projectId) {
       if(!projectRepository.existsById(projectId)) {
           throw new RuntimeException("Project not found with id: " + projectId);
       }
         projectRepository.deleteById(projectId);
    }

    @Override
    public ProjectDTO getProjectById(Long projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectId));
            return projectMapper.toDTO(project);
    }

    @Override
    public List<ProjectDTO> getAllProjects() {
        List<Project>projects = projectRepository.findAll();
        return projectMapper.toDTOList(projects);
    }

    // @Override
    // public ProjectDTO getProjectDetails(Long projectId) {
    //    Project project = projectRepository.findByIdWithDetails(projectId);
    //     if(project == null) throw new RuntimeException("Project not found with id: " + projectId);
    //     return projectMapper.toDTO(project);
    // }

    @Override
public ProjectDTO getProjectDetails(Long projectId) {
    // Lấy Project với Teams
    Project projectWithTeams = projectRepository.findWithTeams(projectId);
    if (projectWithTeams == null) {
        throw new RuntimeException("Project not found with id: " + projectId);
    }

    // Lấy Project với Users
    Project projectWithUsers = projectRepository.findWithUsers(projectId);

    // Gộp dữ liệu
    if (projectWithUsers != null) {
        projectWithTeams.setProjectUsers(projectWithUsers.getProjectUsers());
    }

    return projectMapper.toDTO(projectWithTeams);
}



}
