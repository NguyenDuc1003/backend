package com.example.backend.service;

import java.util.List;

import com.example.backend.dto.TeamDTO;

public interface TeamService {
    TeamDTO createTeam (TeamDTO teamDTO);
    TeamDTO updateTeam(Long teamId, TeamDTO teamDTO);
    void deleteTeam(Long teamId);
    TeamDTO getTeamById(Long teamId);
    List<TeamDTO> getAllTeam();
    TeamDTO getTeamDetails(Long teamId);
}
