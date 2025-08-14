package com.example.backend.serviceimpl;

import com.example.backend.dto.GroupDTO;
import com.example.backend.entity.Board;
import com.example.backend.entity.Group;
import com.example.backend.mapper.GroupMapper;
import com.example.backend.repository.BoardRepository;
import com.example.backend.repository.GroupRepository;
import com.example.backend.service.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GroupServiceImpl implements GroupService {

    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private BoardRepository boardRepository;

    @Autowired
    private GroupMapper groupMapper;

    @Override
    public GroupDTO save(GroupDTO dto) {
        Group group = groupMapper.toEntity(dto);
        Board board = boardRepository.findById(dto.getBoardId())
                .orElseThrow(() -> new RuntimeException("Board không tồn tại"));
        group.setBoard(board);
        return groupMapper.toDTO(groupRepository.save(group));
    }

    @Override
    public GroupDTO update(Long id, GroupDTO dto) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Group không tồn tại"));
        group.setGroupName(dto.getGroupName());
        return groupMapper.toDTO(groupRepository.save(group));
    }

    @Override
    public void delete(Long id) {
        groupRepository.deleteById(id);
    }

    @Override
    public List<GroupDTO> findByBoardId(Long boardId) {
        List<GroupDTO> groups = groupRepository.findByBoard_BoardId(boardId)
                .stream()
                .map(groupMapper::toDTO)
                .collect(Collectors.toList());

        System.out.println("Fetched groups with tasks: " + groups); // 👈 log thử
        return groups;
    }

}
