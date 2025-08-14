package com.example.backend.repository;

import com.example.backend.entity.UserTeam;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserTeamRepository extends JpaRepository<UserTeam,Long > {
}
