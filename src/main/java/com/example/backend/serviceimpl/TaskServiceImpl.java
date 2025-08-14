package com.example.backend.serviceimpl;

import com.example.backend.dto.TaskDTO;
import com.example.backend.entity.Group;
import com.example.backend.entity.Task;
import com.example.backend.mapper.TaskMapper;
import com.example.backend.repository.GroupRepository;
import com.example.backend.repository.TaskRepository;
import com.example.backend.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private TaskMapper taskMapper;

    @Override
    public TaskDTO save(TaskDTO dto) {
        Task task = taskMapper.toEntity(dto);
        Group group = groupRepository.findById(dto.getGroupId())
                .orElseThrow(() -> new RuntimeException("Group không tồn tại"));
        task.setGroup(group);
        return taskMapper.toDTO(taskRepository.save(task));
    }

    @Override
    public TaskDTO update(Long id, TaskDTO dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task không tồn tại"));

        task.setName(dto.getName());
        task.setStatus(dto.getStatus());
        task.setDueDate(dto.getDueDate());
        task.setTimelineStart(dto.getTimelineStart());
        task.setTimelineEnd(dto.getTimelineEnd());
        task.setNotes(dto.getNotes());

        return taskMapper.toDTO(taskRepository.save(task));
    }

    @Override
    public void delete(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public TaskDTO findById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy task"));
        return taskMapper.toDTO(task);
    }

    @Override
    public List<TaskDTO> findByGroupId(Long groupId) {
        return taskRepository.findByGroup_GroupId(groupId)
                .stream()
                .map(taskMapper::toDTO)
                .collect(Collectors.toList());
    }
}
