package com.example.backend.mapper;

import com.example.backend.dto.JobUserDTO;
import com.example.backend.entity.JobUser;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface JobUserMapper {

    @Mapping(source = "job.jobId", target = "jobId")
    @Mapping(source = "job.title", target = "jobTitle")
    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "user.userName", target = "userName")
    @Mapping(source = "user.fullName", target = "userFullName")
    JobUserDTO toDTO(JobUser jobUser);

    @Mapping(source = "jobId", target = "job.jobId")
    @Mapping(source = "userId", target = "user.id")
    JobUser toEntity(JobUserDTO jobUserDTO);

    List<JobUserDTO> toDTOList(List<JobUser> jobUserList);
    List<JobUser> toEntityList(List<JobUserDTO> jobUserDTOList);

    @Mapping(target = "job", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEntityFromDTO(JobUserDTO jobUserDTO, @MappingTarget JobUser jobUser);
}
