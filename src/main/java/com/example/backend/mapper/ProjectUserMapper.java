package com.example.backend.mapper;

import com.example.backend.dto.ProjectUserDTO;
import com.example.backend.entity.Project_user;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectUserMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.userName", target = "userName")
    @Mapping(source = "user.fullName", target = "fullName")
    @Mapping(source = "user.email", target = "email")
    @Mapping(source = "project.projectId", target = "projectId")
    @Mapping(source = "project.projectName", target = "projectName")
    ProjectUserDTO toDTO(Project_user projectUser);

    @Mapping(source = "userId", target = "user.id")
    @Mapping(source = "projectId", target = "project.projectId")
    Project_user toEntity(ProjectUserDTO projectUserDTO);

    List<ProjectUserDTO> toDTOList(List<Project_user> projectUserList);
    List<Project_user> toEntityList(List<ProjectUserDTO> projectUserDTOList);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "project", ignore = true)
    void updateEntityFromDTO(ProjectUserDTO projectUserDTO, @MappingTarget Project_user projectUser);
}
