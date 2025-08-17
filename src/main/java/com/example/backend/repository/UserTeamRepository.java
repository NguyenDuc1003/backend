package com.example.backend.repository;

import com.example.backend.entity.UserTeam;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface UserTeamRepository extends JpaRepository<UserTeam, Long> {
    Void deleteByUserId(Long userId);

    List<UserTeam> findByUserId(Long userId);

    @Query("SELECT ut FROM UserTeam ut WHERE ut.user.id = :userId AND ut.team.teamId = :teamId")
    UserTeam findByUserIdAndTeamId(@Param("userId") Long userId, @Param("teamId") Long teamId);


}
