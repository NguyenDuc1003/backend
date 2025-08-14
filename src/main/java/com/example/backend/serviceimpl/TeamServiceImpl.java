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

    Department department = null;
    if (teamDTO.getDepartmentId() != null) {
        department = departmentRepository.findById(teamDTO.getDepartmentId())
            .orElseThrow(() -> new RuntimeException("Department not found with id: " + teamDTO.getDepartmentId()));
    }

    Team team = teamMapper.toEntity(teamDTO);
    team.setDepartment(department);
    team.setCreatedAt(LocalDateTime.now());
    team.setUpdatedAt(LocalDateTime.now());

   List<UserTeam> userTeams = new ArrayList<>();

if (teamDTO.getUserTeam() != null && !teamDTO.getUserTeam().isEmpty()) {
    for (UserTeamDTO userTeamDTO : teamDTO.getUserTeam()) {
        User user = userRepository.findById(userTeamDTO.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found with id: " + userTeamDTO.getUserId()));

        UserTeam userTeam = new UserTeam();
        userTeam.setUser(user);
        userTeam.setTeam(team);
        userTeam.setCreatedAt(LocalDateTime.now());
        userTeam.setUpdatedAt(LocalDateTime.now());
        userTeam.setJoinedAt(LocalDateTime.now());
        
        // ✅ Sử dụng roleInTeam từ DTO thay vì hard-code "Member"
        userTeam.setRoleInTeam(userTeamDTO.getRoleInTeam() != null ? userTeamDTO.getRoleInTeam() : "Member");
        userTeam.setStatus(userTeamDTO.getStatus() != null ? userTeamDTO.getStatus() : "Active");

        userTeams.add(userTeam);
    }
}

team.setUserTeam(userTeams);

    // --- Handle projectUser (ProjectTeam) ---
    List<ProjectTeam> projectTeams = new ArrayList<>();
    if (teamDTO.getProjectTeams() != null) {
        for (ProjectTeamDTO projectTeamDTO : teamDTO.getProjectTeams()) {
            if (projectTeamDTO.getProjectId() == null) continue;

            Project project = projectRepository.findById(projectTeamDTO.getProjectId())
                .orElseThrow(() -> new RuntimeException("Project not found with id: " + projectTeamDTO.getProjectId()));

            ProjectTeam projectTeam = new ProjectTeam();
            projectTeam.setProject(project);
            projectTeam.setTeam(team);
            
            projectTeam.setRoleInProject(projectTeamDTO.getRoleInProject() != null ? projectTeamDTO.getRoleInProject() : "Member");
            projectTeam.setStatus(projectTeamDTO.getStatus() != null ? projectTeamDTO.getStatus() : "Active");
            projectTeam.setAssignedAt(LocalDateTime.now());
            projectTeam.setCreatedAt(LocalDateTime.now());
            projectTeam.setUpdatedAt(LocalDateTime.now());
            projectTeams.add(projectTeam);
        }
    }
    team.setProjectTeams(projectTeams);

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

}
