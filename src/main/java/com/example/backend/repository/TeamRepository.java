package com.example.backend.repository;

import com.example.backend.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TeamRepository extends JpaRepository<Team,Long> {
@Query("""
    SELECT t FROM Team t
    JOIN FETCH t.department d
    JOIN FETCH t.teamLeader tl
    LEFT JOIN FETCH t.userTeam ut
    LEFT JOIN FETCH t.projectTeams pt
    WHERE t.teamId = :teamId
""")
Team findByIdWithDetails(Long teamId);

    Boolean existsByTeamName(String teamName); // Kiểm tra tên nhóm đã tồn tại hay chưa
    void deleteByTeamId(Long teamId); // Xoá nhóm theo teamId
    Boolean existsByTeamId(Long teamId); // Kiểm tra nhóm theo teamId có tồn tại hay không
    
}
