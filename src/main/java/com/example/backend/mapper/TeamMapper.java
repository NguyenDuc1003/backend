package com.example.backend.mapper;

import com.example.backend.dto.TeamDTO;
import com.example.backend.entity.Team;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {UserTeamsMapper.class, ProjectTeamMapper.class})
public interface TeamMapper {
    @Mapping(target = "userTeam", source = "userTeam")
    @Mapping(target = "projectTeams", source = "projectTeams")  
    @Mapping(source = "department.departmentId", target = "departmentId")
    @Mapping(source = "department.departmentName", target = "departmentName")
    @Mapping(source = "teamLeader.id", target = "teamLeaderId")
    @Mapping(source = "teamLeader.fullName", target = "teamLeaderName")
    @Mapping(source = "teamLeader.email", target = "teamLeaderEmail")
    TeamDTO toDTO(Team team);

    @Mapping(source = "departmentId", target = "department.departmentId")
    @Mapping(source = "teamLeaderId", target = "teamLeader.id")
    Team toEntity(TeamDTO teamDTO);

    List<TeamDTO> toDTOList(List<Team> teamList);
    
    List<Team> toEntityList(List<TeamDTO> teamDTOList);
    
    // Cập nhật entity từ DTO (bỏ qua id và timestamps)
    @Mapping(target = "userTeam", ignore = true)
    @Mapping(target = "projectTeams", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "teamLeader", ignore = true)
    void updateEntityFromDTO(TeamDTO teamDTO, @MappingTarget Team team);
}
