package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entity.Group;

import java.util.List;

public interface GroupRepository  extends JpaRepository<Group ,Long>{
    List<Group> findByBoard_BoardId(Long boardId); // Tìm group theo boardId
}
