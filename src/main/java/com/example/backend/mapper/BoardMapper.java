package com.example.backend.mapper;

import org.mapstruct.Mapper;

import com.example.backend.dto.BoardDTO;
import com.example.backend.entity.Board;

@Mapper(componentModel ="spring")
public interface BoardMapper {
    BoardDTO toDTO(Board entity);
    Board toEntity(BoardDTO dto);
}
