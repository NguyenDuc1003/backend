package com.example.backend.controller;

import com.example.backend.config.JwtUtil;
import com.example.backend.dto.AuthResponse;
import com.example.backend.dto.UserDTO;
import com.example.backend.service.UserService;
import com.example.backend.serviceimpl.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsService userDetailsService;

    @Autowired
    private UserRoleService userRoleService;

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@RequestBody UserDTO userDTO) {
        UserDTO createdUser = userService.register(userDTO);
        return ResponseEntity.ok(createdUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UserDTO userDTO) {
        Authentication authentication =
                authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                        userDTO.getUserName(), userDTO.getPassword()));

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String jwt = jwtUtil.generateToken(userDetails);
        UserDTO user = userService.login(userDTO.getUserName(), userDTO.getPassword());

        return ResponseEntity.ok(new AuthResponse(jwt, user));
    }

    @GetMapping("/{userName}")
    public ResponseEntity<UserDTO> getUserInfo(@PathVariable String userName) {
        UserDTO user = userService.getUserInfo(userName);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable Long id,
            @RequestPart("user") UserDTO userDTO,
            @RequestPart(value = "avatar", required = false) MultipartFile avatarFile)
            throws IOException {

        UserDTO updatedUser = userService.updateUser(id, userDTO, avatarFile);
        return ResponseEntity.ok(updatedUser);
    }

    @PostMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<String> assignRoleToUser(@PathVariable Long userId,
            @PathVariable Long roleId) {
        try {
            userRoleService.assignRoleToUser(userId, roleId);
            return ResponseEntity.ok("Role assigned to user successfully.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        try {
            List<UserDTO> users = userService.getAllUsers();
            return ResponseEntity.ok(users);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<String> removeRoleFromUser(@PathVariable Long userId,
            @PathVariable Long roleId) {
        try {
            userRoleService.removeRoleFromUser(userId, roleId);
            return ResponseEntity.ok("Role removed from user successfully.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
  
    @PostMapping
    public ResponseEntity<UserDTO> createUser(@RequestBody UserDTO userDTO) throws IOException {
        UserDTO createdUser = userService.createUser(userDTO, null);
        return ResponseEntity.ok(createdUser);
    }
    // @GetMapping("/{id}")
    // public ResponseEntity<UserDTO> getUserById(@PathVariable Long id){
    //     UserDTO getuser = userService.getUserById(id);
    //     return ResponseEntity.ok(getuser);
    // }
}
