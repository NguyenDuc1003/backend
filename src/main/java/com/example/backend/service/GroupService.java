package com.example.backend.service;

import com.example.backend.dto.GroupDTO;

import java.util.List;

public interface GroupService {
    GroupDTO save(GroupDTO dto);
    GroupDTO update(Long id, GroupDTO dto);
    void delete(Long id);
    List<GroupDTO> findByBoardId(Long boardId);
}
