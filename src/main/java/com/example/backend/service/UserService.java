package com.example.backend.service;

import com.example.backend.dto.UserDTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

public interface UserService {
    UserDTO register(UserDTO userDTO);
    UserDTO login(String userName, String password);
    UserDTO getUserInfo(String userName);
    String saveLogo(MultipartFile file) throws IOException;
    UserDTO updateUser(Long id, UserDTO userDTO, MultipartFile avatarFile) throws IOException;
    List<UserDTO> getAllUsers();
    UserDTO createUser(UserDTO userDTO, MultipartFile avatarFile) throws IOException;
    UserDTO getUserById(Long id);
}
