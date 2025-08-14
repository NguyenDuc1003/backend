package com.example.backend.service;

import com.example.backend.dto.TaskDTO;

import java.util.List;

public interface TaskService {
    TaskDTO save(TaskDTO dto);
    TaskDTO update(Long id, TaskDTO dto);
    void delete(Long id);
    TaskDTO findById(Long id);
    List<TaskDTO> findByGroupId(Long groupId);
}
