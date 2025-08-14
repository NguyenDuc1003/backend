package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.backend.entity.ProjectTeam;

public interface ProjectTeamRepository extends JpaRepository<ProjectTeam, Long> {
    
    
}
