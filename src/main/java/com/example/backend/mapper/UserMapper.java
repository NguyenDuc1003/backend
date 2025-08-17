package com.example.backend.mapper;

import com.example.backend.dto.PermissionDTO;
import com.example.backend.dto.UserDTO;
import com.example.backend.dto.UserTeamDTO;
import com.example.backend.entity.User;
import com.example.backend.entity.User_Role;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(target = "userRole", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "department", ignore = true)
    @Mapping(target = "projectUser", ignore = true)
    @Mapping(source = "userTeam", target = "userTeam")
    User toEntity(UserDTO dto);
    // Chuyển từ User sang UserDTO, bao gồm cả thông tin về role và permission

    default UserDTO toDTO(User entity) {
        if (entity == null) {
            return null;
        }

        UserDTO dto = new UserDTO();
        dto.setId(entity.getId());
        dto.setUserName(entity.getUserName());
        dto.setEmail(entity.getEmail());
        dto.setPassword(entity.getPassword()); // Lưu ý, có thể cần phải ẩn password nếu không muốn
                                               // trả về
        dto.setAvatar(entity.getAvatar());

        // Map các trường bổ sung
        dto.setTelephone(entity.getTelephone());
        dto.setPosition(entity.getPosition());
        dto.setBio(entity.getBio());
        dto.setAddress(entity.getAddress());
        dto.setFullName(entity.getFullName());
        dto.setStatus(entity.getStatus());
        dto.setFirstName(entity.getFirstName());
        dto.setLastName(entity.getLastName());
        dto.setCreatedAt(entity.getCreatedAt());
        dto.setUpdatedAt(entity.getUpdatedAt());
        dto.setJoindate(entity.getJoindate());
        dto.setLastLogin(entity.getLastLogin());

        // Map department info
        if (entity.getDepartment() != null) {
            dto.setDepartmentId(entity.getDepartment().getDepartmentId());
            dto.setDepartmentName(entity.getDepartment().getDepartmentName());
        }


        if (entity.getUserTeam() != null && !entity.getUserTeam().isEmpty()) {
            dto.setUserTeam(entity.getUserTeam().stream().map(userTeam -> {
                UserTeamDTO utd = new UserTeamDTO();
                utd.setId(userTeam.getId()); // id của quan hệ user_team

                if (userTeam.getUser() != null) {
                    utd.setUserId(userTeam.getUser().getId()); // lấy userId đúng
                }

                if (userTeam.getTeam() != null) {
                    utd.setTeamId(userTeam.getTeam().getTeamId());
                    utd.setTeamName(userTeam.getTeam().getTeamName());
                }

                utd.setRoleInTeam(userTeam.getRoleInTeam());
                utd.setStatus(userTeam.getStatus());
                utd.setJoinedAt(userTeam.getJoinedAt());
                return utd;
            }).collect(Collectors.toList()));
        }



        // Kiểm tra xem entity có role không, nếu có thì lấy thông tin về role và permission
        if (entity.getUserRole() != null && !entity.getUserRole().isEmpty()) {
            User_Role userRole = entity.getUserRole().iterator().next(); // Giả sử 1 user có 1 role

            // Lấy thông tin role
            dto.setRoleId(userRole.getRole().getId());
            dto.setRoleName(userRole.getRole().getName());

            dto.setPermissions(userRole.getRole().getRolePermissions().stream()
                    .map(rp -> new PermissionDTO(rp.getPermission().getId(),
                            rp.getPermission().getCode(), rp.getPermission().getDescription(),
                            rp.getPermission().getModule().getId(), rp.getPermission().getType(), // thêm
                                                                                                  // type
                            rp.getPermission().getModule().getName() // thêm module name
                    )).collect(Collectors.toList()));

        }

        return dto;
    }

    List<UserDTO> toDTOList(List<User> userList);

    List<User> toEntityList(List<UserDTO> userDTOList);
}
