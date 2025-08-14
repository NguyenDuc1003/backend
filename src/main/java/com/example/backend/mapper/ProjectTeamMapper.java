package com.example.backend.mapper;

import com.example.backend.dto.ProjectTeamDTO;
import com.example.backend.entity.ProjectTeam;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectTeamMapper {

    @Mapping(source = "team.teamId", target = "teamId")
    @Mapping(source = "team.teamName", target = "teamName")
    @Mapping(source = "team.description", target = "teamDescription")
    @Mapping(source = "project.projectId", target = "projectId")
    @Mapping(source = "project.projectName", target = "projectName")
    ProjectTeamDTO toDTO(ProjectTeam projectTeam);

    @Mapping(source = "teamId", target = "team.teamId")
    @Mapping(source = "projectId", target = "project.projectId")
    ProjectTeam toEntity(ProjectTeamDTO projectTeamDTO);

    List<ProjectTeamDTO> toDTOList(List<ProjectTeam> projectTeamList);
    List<ProjectTeam> toEntityList(List<ProjectTeamDTO> projectTeamDTOList);

    @Mapping(target = "team", ignore = true)
    @Mapping(target = "project", ignore = true)
    void updateEntityFromDTO(ProjectTeamDTO projectTeamDTO, @MappingTarget ProjectTeam projectTeam);
}
