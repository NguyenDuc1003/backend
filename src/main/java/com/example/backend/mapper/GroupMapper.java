package com.example.backend.mapper;

import com.example.backend.dto.GroupDTO;
import com.example.backend.entity.Board;
import com.example.backend.entity.Group;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    @Mapping(source = "board.boardId", target = "boardId")
    @Mapping(source = "tasks", target = "tasks")

    GroupDTO toDTO(Group group);

    @Mapping(target = "board", ignore = true)
    @Mapping(source = "tasks", target = "tasks")// set bằng tay ở service
    Group toEntity(GroupDTO dto);
}
