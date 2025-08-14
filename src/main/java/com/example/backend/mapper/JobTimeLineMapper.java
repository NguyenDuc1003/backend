package com.example.backend.mapper;

import com.example.backend.dto.JobTimeLineDTO;
import com.example.backend.entity.JobTimeLine;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface JobTimeLineMapper {

    @Mapping(source = "job.jobId", target = "jobId")
    @Mapping(source = "job.title", target = "jobTitle")
    @Mapping(source = "dependency.id", target = "dependencyId")
    @Mapping(source = "dependency.title", target = "dependencyTitle")
    JobTimeLineDTO toDTO(JobTimeLine jobTimeLine);

    @Mapping(source = "jobId", target = "job.jobId")
    @Mapping(source = "dependencyId", target = "dependency.id")
    JobTimeLine toEntity(JobTimeLineDTO jobTimeLineDTO);

    List<JobTimeLineDTO> toDTOList(List<JobTimeLine> jobTimeLineList);
    List<JobTimeLine> toEntityList(List<JobTimeLineDTO> jobTimeLineDTOList);

    @Mapping(target = "job", ignore = true)
    @Mapping(target = "dependency", ignore = true)
    void updateEntityFromDTO(JobTimeLineDTO jobTimeLineDTO, @MappingTarget JobTimeLine jobTimeLine);
}
