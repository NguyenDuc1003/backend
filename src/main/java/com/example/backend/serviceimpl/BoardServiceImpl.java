package com.example.backend.serviceimpl;

import com.example.backend.dto.BoardDTO;
import com.example.backend.entity.Board;
import com.example.backend.mapper.BoardMapper;
import com.example.backend.repository.BoardRepository;
import com.example.backend.service.BoardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BoardServiceImpl implements BoardService {

    @Autowired
    private BoardRepository boardRepository;

    @Autowired
    private BoardMapper boardMapper;

    @Override
    public List<BoardDTO> findAll() {
        return boardRepository.findAll()
                .stream()
                .map(boardMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BoardDTO findById(Long id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board không tồn tại"));
        return boardMapper.toDTO(board);
    }

    @Override
    public BoardDTO save(BoardDTO dto) {
        Board board = boardMapper.toEntity(dto);
        return boardMapper.toDTO(boardRepository.save(board));
    }

    @Override
    public BoardDTO update(Long id, BoardDTO dto) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Board không tồn tại"));
        board.setBoardName(dto.getBoardName());
        board.setDescription(dto.getDescription());
        return boardMapper.toDTO(boardRepository.save(board));
    }

    @Override
    public void delete(Long id) {
        boardRepository.deleteById(id);
    }
}
