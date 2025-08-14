package com.example.backend.service;

import com.example.backend.dto.BoardDTO;

import java.util.List;

public interface BoardService {
    List<BoardDTO> findAll();
    BoardDTO findById(Long id);
    BoardDTO save(BoardDTO dto);
    BoardDTO update(Long id, BoardDTO dto);
    void delete(Long id);
}
