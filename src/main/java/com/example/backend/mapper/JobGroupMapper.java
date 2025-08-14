package com.example.backend.mapper;

import com.example.backend.dto.JobGroupDTO;
import com.example.backend.entity.JobGroup;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {JobMapper.class})
public interface JobGroupMapper {

    @Mapping(source = "company.companyId", target = "companyId")
    @Mapping(source = "company.companyName", target = "companyName")
    @Mapping(source = "project.projectId", target = "projectId")
    @Mapping(source = "project.projectName", target = "projectName")
    @Mapping(source = "department.departmentId", target = "departmentId")
    @Mapping(source = "department.departmentName", target = "departmentName")
    @Mapping(source = "team.teamId", target = "teamId")
    @Mapping(source = "team.teamName", target = "teamName")
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.fullName", target = "userName")
    JobGroupDTO toDTO(JobGroup jobGroup);

    @Mapping(source = "companyId", target = "company.companyId")
    @Mapping(source = "projectId", target = "project.projectId")
    @Mapping(source = "departmentId", target = "department.departmentId")
    @Mapping(source = "teamId", target = "team.teamId")
    @Mapping(source = "userId", target = "user.id")
    @Mapping(target = "jobs", ignore = true)
    JobGroup toEntity(JobGroupDTO jobGroupDTO);

    List<JobGroupDTO> toDTOList(List<JobGroup> jobGroupList);
    List<JobGroup> toEntityList(List<JobGroupDTO> jobGroupDTOList);

    @Mapping(target = "jobs", ignore = true)
    @Mapping(target = "company", ignore = true)
    @Mapping(target = "project", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "team", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEntityFromDTO(JobGroupDTO jobGroupDTO, @MappingTarget JobGroup jobGroup);
}
