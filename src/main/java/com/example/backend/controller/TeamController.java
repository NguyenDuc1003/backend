package com.example.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.dto.TeamDTO;
import com.example.backend.service.TeamService;
@RestController
@RequestMapping("/api/teams")
public class TeamController {
    @Autowired
    private TeamService teamService;

    @PostMapping
    public ResponseEntity<TeamDTO>createTeam(@RequestBody TeamDTO teamDTO){
        TeamDTO createTeam = teamService.createTeam(teamDTO);
        return ResponseEntity.ok(createTeam);
    }
    
    @PutMapping("/{teamId}")
    public ResponseEntity<TeamDTO>updateTeam(@PathVariable Long teamId , @RequestBody TeamDTO teamDTO){
        TeamDTO updateTeam = teamService.updateTeam(teamId, teamDTO);
        return ResponseEntity.ok(updateTeam);
    }
    @DeleteMapping("/{teamId}")
    public ResponseEntity<Void>deleteTeam(@PathVariable Long teamId){
        teamService.deleteTeam(teamId);
        return ResponseEntity.noContent().build();

    }
    @GetMapping("/{teamId}/details")
    public ResponseEntity<TeamDTO>getTeamDetails(@PathVariable Long teamId){
        TeamDTO teamDetails = teamService.getTeamDetails(teamId);
        return ResponseEntity.ok(teamDetails);
    }
    @GetMapping("/{teamId}")
    public ResponseEntity<TeamDTO>getTeamById(@PathVariable Long teamId){
        TeamDTO team = teamService.getTeamById(teamId);
        if (team == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(team);
    }
    @GetMapping
    public ResponseEntity<List<TeamDTO>>getAllTeam(){
        List<TeamDTO> allTeam = teamService.getAllTeam();
        return ResponseEntity.ok(allTeam);
    }
}

