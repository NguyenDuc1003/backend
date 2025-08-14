package com.example.backend.mapper;

import com.example.backend.dto.ProjectDTO;
import com.example.backend.entity.Project;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {ProjectUserMapper.class, ProjectTeamMapper.class})
public interface ProjectMapper {

    @Mapping(source = "company.companyId", target = "companyId")
    @Mapping(source = "company.companyName", target = "companyName")
    @Mapping(source = "department.departmentId", target = "departmentId")
    @Mapping(source = "department.departmentName", target = "departmentName")
    ProjectDTO toDTO(Project project);

    @Mapping(source = "companyId", target = "company.companyId")
    @Mapping(source = "departmentId", target = "department.departmentId")
    Project toEntity(ProjectDTO projectDTO);

    List<ProjectDTO> toDTOList(List<Project> projectList);
    List<Project> toEntityList(List<ProjectDTO> projectDTOList);

    @Mapping(target = "projectUsers", ignore = true)
    @Mapping(target = "projectTeams", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "department", ignore = true)
    void updateEntityFromDTO(ProjectDTO projectDTO, @MappingTarget Project project);
}
