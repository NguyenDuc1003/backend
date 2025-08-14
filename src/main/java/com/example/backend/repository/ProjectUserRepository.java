package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entity.Project_user;

public interface ProjectUserRepository extends JpaRepository<Project_user, Long> {
    
    
}
