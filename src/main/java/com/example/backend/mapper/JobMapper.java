package com.example.backend.mapper;

import com.example.backend.dto.JobDTO;
import com.example.backend.entity.Job;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {JobTimeLineMapper.class, JobUserMapper.class})
public interface JobMapper {

    @Mapping(source = "jobGroup.id", target = "jobGroupId")
    @Mapping(source = "jobGroup.jobGroupName", target = "jobGroupName")
    @Mapping(source = "assignee.id", target = "assigneeId")
    @Mapping(source = "assignee.fullName", target = "assigneeName")
    @Mapping(source = "project.projectId", target = "projectId")
    @Mapping(source = "project.projectName", target = "projectName")
    @Mapping(source = "jobTimeLines", target = "jobTimeLineIds", qualifiedByName = "mapJobTimeLineIds")
    @Mapping(source = "jobUsers", target = "jobUserIds", qualifiedByName = "mapJobUserIds")
    JobDTO toDTO(Job job);

    // @Mapping(source = "jobGroupId", target = "jobGroup.id")
    @Mapping(source = "assigneeId", target = "assignee.id")
    @Mapping(source = "projectId", target = "project.projectId")
    @Mapping(target = "jobTimeLines", ignore = true)
    @Mapping(target = "jobUsers", ignore = true)
    Job toEntity(JobDTO jobDTO);

    List<JobDTO> toDTOList(List<Job> jobList);
    List<Job> toEntityList(List<JobDTO> jobDTOList);

    @Mapping(target = "jobTimeLines", ignore = true)
    @Mapping(target = "jobUsers", ignore = true)
    // @Mapping(target = "jobGroup", ignore = true)
    @Mapping(target = "jobId", ignore = true)
    @Mapping(target = "assignee", ignore = true)
    @Mapping(target = "project", ignore = true)
    void updateEntityFromDTO(JobDTO jobDTO, @MappingTarget Job job);

    @Named("mapJobTimeLineIds")
    default List<Long> mapJobTimeLineIds(List<com.example.backend.entity.JobTimeLine> jobTimeLines) {
        if (jobTimeLines == null) {
            return null;
        }
        return jobTimeLines.stream()
                .map(com.example.backend.entity.JobTimeLine::getId)
                .toList();
    }

    @Named("mapJobUserIds")
    default List<Long> mapJobUserIds(List<com.example.backend.entity.JobUser> jobUsers) {
        if (jobUsers == null) {
            return null;
        }
        return jobUsers.stream()
                .map(com.example.backend.entity.JobUser::getId)
                .toList();
    }
}
