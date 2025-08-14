package com.example.backend.mapper;

import com.example.backend.dto.UserTeamDTO;
import com.example.backend.entity.Team;
import com.example.backend.entity.UserTeam;
import com.example.backend.entity.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring" , uses = {UserMapper.class})
public interface UserTeamsMapper {
    @Mapping(target = "user", source = "user")
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "teamId", source = "team.teamId")
    @Mapping(target = "teamName", source = "team.teamName")
    UserTeamDTO toDTO(UserTeam userTeam);
    UserTeam toEntity(UserTeamDTO userTeamDTO);

    List<UserTeamDTO> toDTOList(List<UserTeam> userTeamList);
    
    List<UserTeam> toEntityList(List<UserTeamDTO> userTeamDTOList);

    // Phương thức helper để tạo entity đầy đủ
    default UserTeam toEntityWithReferences(UserTeamDTO dto, User user, Team team) {
        UserTeam entity = toEntity(dto);
        entity.setUser(user);
        entity.setTeam(team);
        return entity;
    }
    void updateEntityFromDTO(UserTeamDTO userTeamDTO, @MappingTarget UserTeam userTeam);
}
