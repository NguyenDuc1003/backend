package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entity.Task;

import java.util.List;

public interface TaskRepository extends JpaRepository <Task ,Long> {
    List<Task> findByGroup_GroupId(Long groupId); // Tìm task theo groupId
}
