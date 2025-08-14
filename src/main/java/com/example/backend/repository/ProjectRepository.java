package com.example.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.backend.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    @Query("""
            SELECT p FROM Project p
            LEFT JOIN FETCH p.projectTeams pt
            LEFT JOIN FETCH p.projectUsers pu
            LEFT JOIN FETCH pu.user u
            LEFT JOIN FETCH pt.team t
            LEFT JOIN FETCH t.department d
            LEFT JOIN FETCH d.company c
            WHERE p.projectId = :projectId
            """)
    Project findByIdWithDetails(Long projectId);
    Boolean existsByProjectName(String projectName); // Kiểm tra tên dự án đã tồn tại hay chưa
    void deleteByProjectId(Long projectId); // Xoá dự án theo projectId
    Boolean existsByProjectId(Long projectId); // Kiểm tra dự án theo projectId
    @Query("""
    SELECT p FROM Project p
    LEFT JOIN FETCH p.projectTeams pt
    LEFT JOIN FETCH pt.team t
    LEFT JOIN FETCH t.department d
    LEFT JOIN FETCH d.company c
    WHERE p.projectId = :projectId
""")
Project findWithTeams(Long projectId);

@Query("""
    SELECT p FROM Project p
    LEFT JOIN FETCH p.projectUsers pu
    LEFT JOIN FETCH pu.user u
    WHERE p.projectId = :projectId
""")
Project findWithUsers(Long projectId);

}
