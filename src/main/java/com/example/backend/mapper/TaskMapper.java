package com.example.backend.mapper;

import com.example.backend.dto.TaskDTO;
import com.example.backend.entity.Task;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface TaskMapper {

    @Mapping(source = "group.groupId", target = "groupId")
    TaskDTO toDTO(Task task);

    @Mapping(target = "group", ignore = true) // set ở service
    Task toEntity(TaskDTO dto);
}
