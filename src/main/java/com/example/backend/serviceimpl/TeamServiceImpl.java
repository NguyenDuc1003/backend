package com.example.backend.serviceimpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.dto.ProjectTeamDTO;
import com.example.backend.dto.TeamDTO;
import com.example.backend.dto.UserTeamDTO;
import com.example.backend.entity.Department;
import com.example.backend.entity.Project;
import com.example.backend.entity.ProjectTeam;
import com.example.backend.entity.Team;
import com.example.backend.entity.User;
import com.example.backend.entity.UserTeam;
import com.example.backend.mapper.TeamMapper;
import com.example.backend.repository.DepartmentRepository;
import com.example.backend.repository.ProjectRepository;
import com.example.backend.repository.TeamRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.TeamService;

@Service

public class TeamServiceImpl implements TeamService {
    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private TeamMapper teamMapper;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProjectRepository projectRepository;
    @Override
    public TeamDTO createTeam(TeamDTO teamDTO) {
        if (teamRepository.existsByTeamName(teamDTO.getTeamName())) {
            throw new RuntimeException("Team already exists with name: " + teamDTO.getTeamName());
        }

        Department department = departmentRepository.findById(teamDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Team team = teamMapper.toEntity(teamDTO);
        team.setDepartment(department);
        team.setCreatedAt(LocalDateTime.now());
        team.setUpdatedAt(LocalDateTime.now());

        team.setUserTeam(buildUserTeams(teamDTO.getUserTeam(), team));
        team.setProjectTeams(buildProjectTeams(teamDTO.getProjectTeams(), team));

        Team savedTeam = teamRepository.save(team);
        return teamMapper.toDTO(savedTeam);
    }
    @Override
    public TeamDTO updateTeam(Long teamId, TeamDTO teamDTO) {
       Team existingTeam = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + teamId));
    
        // MapStruct hỗ trợ cập nhật vào entity có sẵn
        teamMapper.updateEntityFromDTO(teamDTO, existingTeam);

        if (teamDTO.getDepartmentId() != null) {
            Department department = departmentRepository.findById(teamDTO.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department not found with id: " + teamDTO.getDepartmentId()));
            existingTeam.setDepartment(department);
        }

        Team updatedTeam = teamRepository.save(existingTeam);
        return teamMapper.toDTO(updatedTeam);
    }
    @Override
    public void deleteTeam(Long teamId) {
       if(!teamRepository.existsById(teamId)){
            throw new RuntimeException("Team not found with id: " + teamId);
        }
       teamRepository.deleteById(teamId);
    }
    @Override
    public TeamDTO getTeamById(Long teamId) {
      Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + teamId));
             return teamMapper.toDTO(team);
    }
    @Override
    public List<TeamDTO> getAllTeam() {
        List<Team> team = teamRepository.findAll();
        return teamMapper.toDTOList(team);
    }
    @Override
    public TeamDTO getTeamDetails(Long teamId) {
       Team team = teamRepository.findByIdWithDetails(teamId);
       if(team == null){
            throw new RuntimeException("Team not found with id: " + teamId);
        }
        return teamMapper.toDTO(team);
       }
    private List<UserTeam> buildUserTeams(List<UserTeamDTO> userTeamDTOs, Team team) {
        List<UserTeam> userTeams = new ArrayList<>();

        if (userTeamDTOs != null && !userTeamDTOs.isEmpty()) {
            for (UserTeamDTO dto : userTeamDTOs) {
                User user = userRepository.findById(dto.getUserId())
                        .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getUserId()));
                UserTeam userTeam = new UserTeam();
                userTeam.setTeam(team);
                userTeam.setUser(user);
                userTeam.setRoleInTeam(dto.getRoleInTeam() != null ? dto.getRoleInTeam() : "Member");
                userTeam.setStatus(dto.getStatus() != null ? dto.getStatus() : "Active");
                userTeam.setJoinedAt(LocalDateTime.now());
                userTeam.setCreatedAt(LocalDateTime.now());
                userTeam.setUpdatedAt(LocalDateTime.now());

                userTeams.add(userTeam);
            }
        }
        return userTeams;
    }
    private List<ProjectTeam> buildProjectTeams(List<ProjectTeamDTO> projectTeamDTOs, Team team) {
        List<ProjectTeam> projectTeams = new ArrayList<>();

        if (projectTeamDTOs != null && !projectTeamDTOs.isEmpty()) {
            for (ProjectTeamDTO dto : projectTeamDTOs) {
                Project project = projectRepository.findById(dto.getProjectId())
                        .orElseThrow(() -> new RuntimeException("Project not found with id: " + dto.getProjectId()));
                ProjectTeam projectTeam = new ProjectTeam();
                projectTeam.setTeam(team);
                projectTeam.setProject(project);
                projectTeam.setRoleInProject(dto.getRoleInProject() != null ? dto.getRoleInProject() : "Member");
                projectTeam.setStatus(dto.getStatus() != null ? dto.getStatus() : "Active");
                projectTeam.setAssignedAt(LocalDateTime.now());
                projectTeam.setCreatedAt(LocalDateTime.now());
                projectTeam.setUpdatedAt(LocalDateTime.now());

                projectTeams.add(projectTeam);
            }
        }
        return projectTeams;
    }
}
