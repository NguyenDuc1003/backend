package com.example.backend.serviceimpl;

import com.example.backend.dto.PermissionDTO;
import com.example.backend.dto.UserDTO;
import com.example.backend.dto.UserDepartmentsDTO;
import com.example.backend.dto.UserTeamDTO;
import com.example.backend.entity.*;
import com.example.backend.mapper.UserMapper;
import com.example.backend.repository.*;
import com.example.backend.service.UserService;

import jakarta.validation.OverridesAttribute;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private TeamRepository teamRepository;
    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private UserDepartmentRepository userDepartmentRepository;
    @Autowired
    private UserTeamRepository userTeamRepository;

    @Override
    public UserDTO register(UserDTO userDTO) {
        // Kiểm tra nếu tên đăng nhập đã tồn tại trong hệ thống
        Optional<User> existing = userRepository.findByUserName(userDTO.getUserName());
        if (existing.isPresent()) {
            throw new RuntimeException("Username đã tồn tại");
        }
        // Chuyển đổi từ UserDTO sang User
        User user = userMapper.toEntity(userDTO);
        user.setCreatedAt(LocalDateTime.now());
        // Mã hóa mật khẩu trước khi lưu
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Lưu user vào database
        User saved = userRepository.save(user);

        // Trả về UserDTO từ User đã được lưu
        return userMapper.toDTO(saved);
    }


    @Override
    public UserDTO login(String userName, String rawPassword) {
        // Tìm kiếm người dùng trong database theo tên đăng nhập
        User user = userRepository.findByUserName(userName)
                .orElseThrow(() -> new RuntimeException("Tài khoản không tồn tại"));

        // Kiểm tra mật khẩu
        if (!passwordEncoder.matches(rawPassword, user.getPassword())) {
            throw new RuntimeException("Sai mật khẩu");
        }

        // Chuyển đổi User sang UserDTO, bao gồm thông tin về role và permissions
        UserDTO userDTO = userMapper.toDTO(user);

        return userDTO;
    }


    @Override
    public UserDTO getUserInfo(String userName) {
        // Tìm kiếm người dùng trong database theo tên đăng nhập
        User user = userRepository.findByUserName(userName)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));
        // Trả về thông tin người dùng dưới dạng UserDTO, bao gồm thông tin role và permissions
        return userMapper.toDTO(user);
    }

    @Override
    public String saveLogo(MultipartFile file) throws IOException {
        // Tạo tên file duy nhất cho logo
        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path path = Paths.get("uploads");

        // Tạo thư mục nếu chưa tồn tại
        Files.createDirectories(path);

        // Lưu logo vào thư mục uploads
        Files.copy(file.getInputStream(), path.resolve(fileName),
                StandardCopyOption.REPLACE_EXISTING);
        return "/uploads/" + fileName;
    }

    @Override
    public List<UserDTO> getAllUsers() {
        List<User> users = userRepository.findAll();

        System.out.println("🔍 Danh sách users trong DB:");
        users.forEach(u -> System.out.println(u.getUserName()));

        List<UserDTO> result = users.stream().map(userMapper::toDTO).collect(Collectors.toList());

        System.out.println("✅ Tổng số users: " + result.size());
        return result;
    }



    @Override
    public UserDTO updateUser(Long id, UserDTO userDTO, MultipartFile avatarFile)
            throws IOException {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        // ====== Cập nhật thông tin cơ bản ======
        if (userDTO.getUserName() != null)
            user.setUserName(userDTO.getUserName());
        if (userDTO.getEmail() != null)
            user.setEmail(userDTO.getEmail());
        if (userDTO.getPassword() != null && !userDTO.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }
        if (userDTO.getTelephone() != null)
            user.setTelephone(userDTO.getTelephone());
        if (userDTO.getAddress() != null)
            user.setAddress(userDTO.getAddress());
        if (userDTO.getFullName() != null)
            user.setFullName(userDTO.getFullName());

        // ====== Cập nhật Avatar ======
        if (avatarFile != null && !avatarFile.isEmpty()) {
            String avatarUrl = saveLogo(avatarFile);
            user.setAvatar(avatarUrl);
        }

        // ====== Cập nhật Department ======
        if (userDTO.getDepartmentId() != null) {
            Department dept = departmentRepository.findById(userDTO.getDepartmentId())
                    .orElseThrow(() -> new RuntimeException("Department không tồn tại"));
            user.setDepartment(dept);
        } else {
            user.setDepartment(null); // cho phép clear department
        }

        // ====== Cập nhật Team ======
        if (userDTO.getUserTeam() != null) {
            // Lấy danh sách teamId trong DTO
            Set<Long> dtoTeamIds = userDTO.getUserTeam().stream().map(UserTeamDTO::getTeamId)
                    .collect(Collectors.toSet());

            // Xoá những team không còn trong DTO
            List<UserTeam> existingTeams = userTeamRepository.findByUserId(user.getId());
            for (UserTeam existing : existingTeams) {
                if (!dtoTeamIds.contains(existing.getTeam().getTeamId())) {
                    userTeamRepository.delete(existing);
                }
            }

            // Update hoặc thêm mới team
            for (UserTeamDTO teamDTO : userDTO.getUserTeam()) {
                Team team = teamRepository.findById(teamDTO.getTeamId())
                        .orElseThrow(() -> new RuntimeException("Team không tồn tại"));

                UserTeam existing =
                        userTeamRepository.findByUserIdAndTeamId(user.getId(), teamDTO.getTeamId());
                if (existing != null) {
                    existing.setRoleInTeam(teamDTO.getRoleInTeam());
                    existing.setUpdatedAt(LocalDateTime.now());
                    userTeamRepository.save(existing);
                } else {
                    UserTeam newTeam = new UserTeam(id, user, team, null, "ACTIVE", null,
                            LocalDateTime.now(), null);
                    newTeam.setRoleInTeam(
                            teamDTO.getRoleInTeam() != null ? teamDTO.getRoleInTeam() : "MEMBER");
                    userTeamRepository.save(newTeam);
                }
            }
        }

        user.setUpdatedAt(LocalDateTime.now());
        User updated = userRepository.save(user);

        return userMapper.toDTO(updated);
    }

    @Override
    public UserDTO createUser(UserDTO userDTO, MultipartFile avatarFile) {
        // Kiểm tra nếu tên đăng nhập đã tồn tại trong hệ thống
        Optional<User> existing = userRepository.findByUserName(userDTO.getUserName());
        if (existing.isPresent()) {
            throw new RuntimeException("Username đã tồn tại");
        }
        Department department = departmentRepository.findById(userDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));


        // Chuyển đổi từ UserDTO sang User
        User user = userMapper.toEntity(userDTO);
        user.setDepartment(department);
        user.setUpdatedAt(LocalDateTime.now());
        // Mã hóa mật khẩu trước khi lưu
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // Lưu logo nếu có
        if (avatarFile != null && !avatarFile.isEmpty()) {
            try {
                String avatarUrl = saveLogo(avatarFile);
                user.setAvatar(avatarUrl);
            } catch (IOException e) {
                throw new RuntimeException("Lỗi khi lưu logo: " + e.getMessage());
            }
        }
        user.setUserTeam(buildUserTeams(userDTO.getUserTeam(), user));
        User saved = userRepository.save(user);

        // Trả về UserDTO từ User đã được lưu
        return userMapper.toDTO(saved);
    }

    //
    // private List<UserDepartments> buildUserDepartments(List<UserDepartmentsDTO>
    // userDepartmentsDTOs, User user){
    // List <UserDepartments> userDepartments = new ArrayList<>();
    // if (userDepartmentsDTOs != null && !userDepartmentsDTOs.isEmpty()) {
    // for (UserDepartmentsDTO dto : userDepartmentsDTOs) {
    // Department department = departmentRepository.findById(dto.getDepartmentId())
    // .orElseThrow(() -> new RuntimeException("Department not found with id: " +
    // dto.getDepartmentId()));
    // UserDepartments userDepartment = new UserDepartments();
    // userDepartment.setUser(user);
    // userDepartment.setDepartment(department);
    // userDepartment.setJoinedAt(LocalDateTime.now());
    // userDepartment.setStatus(dto.getStatus() != null ? dto.getStatus() : "ACTIVE");
    // userDepartment.setCreatedAt(LocalDateTime.now());
    // userDepartment.setUpdatedAt(LocalDateTime.now());
    // userDepartments.add(userDepartment);
    // }
    // }
    // return userDepartments;
    // }

    private List<UserTeam> buildUserTeams(List<UserTeamDTO> userTeamDTOs, User user) {
        List<UserTeam> userTeams = new ArrayList<>();

        if (userTeamDTOs != null && !userTeamDTOs.isEmpty()) {
            for (UserTeamDTO dto : userTeamDTOs) {
                Team team = teamRepository.findById(dto.getTeamId()).orElseThrow(
                        () -> new RuntimeException("User not found with id: " + dto.getUserId()));
                UserTeam userTeam = new UserTeam();
                userTeam.setTeam(team);
                userTeam.setUser(user);
                userTeam.setRoleInTeam(
                        dto.getRoleInTeam() != null ? dto.getRoleInTeam() : "Member");
                userTeam.setStatus(dto.getStatus() != null ? dto.getStatus() : "Active");
                userTeam.setJoinedAt(LocalDateTime.now());
                userTeam.setCreatedAt(LocalDateTime.now());
                userTeam.setUpdatedAt(LocalDateTime.now());

                userTeams.add(userTeam);
            }
        }
        return userTeams;
    }
    @Override
    public UserDTO getUserById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return userMapper.toDTO(user);
    }
}
