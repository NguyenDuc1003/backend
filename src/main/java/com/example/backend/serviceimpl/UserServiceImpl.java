package com.example.backend.serviceimpl;

import com.example.backend.dto.PermissionDTO;
import com.example.backend.dto.UserDTO;
import com.example.backend.entity.User;
import com.example.backend.entity.User_Role;
import com.example.backend.mapper.UserMapper;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;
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

    @Override
    public UserDTO register(UserDTO userDTO) {
        // Kiểm tra nếu tên đăng nhập đã tồn tại trong hệ thống
        Optional<User> existing = userRepository.findByUserName(userDTO.getUserName());
        if (existing.isPresent()) {
            throw new RuntimeException("Username đã tồn tại");
        }

        // Chuyển đổi từ UserDTO sang User
        User user = userMapper.toEntity(userDTO);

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
        Files.copy(file.getInputStream(), path.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
        return "/uploads/" + fileName;
    }

    @Override
    public List<UserDTO> getAllUsers() {
        List<User> users = userRepository.findAll();

        System.out.println("🔍 Danh sách users trong DB:");
        users.forEach(u -> System.out.println(u.getUserName()));

        List<UserDTO> result = users.stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());

        System.out.println("✅ Tổng số users: " + result.size());
        return result;
    }



    @Override
    public UserDTO updateUser(Long id, UserDTO userDTO, MultipartFile avatarFile)
            throws IOException {
        // Tìm kiếm người dùng trong database theo ID
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng"));

        // Cập nhật các trường thông tin người dùng nếu có thay đổi
        if (userDTO.getUserName() != null)
            user.setUserName(userDTO.getUserName());
        if (userDTO.getEmail() != null)
            user.setEmail(userDTO.getEmail());
        if (userDTO.getPassword() != null && !userDTO.getPassword().isEmpty()) {
            user.setPassword(passwordEncoder.encode(userDTO.getPassword()));
        }

        // Nếu có file avatar thì lưu và cập nhật đường dẫn avatar
        if (avatarFile != null && !avatarFile.isEmpty()) {
            String avatarUrl = saveLogo(avatarFile);
            user.setAvatar(avatarUrl);
        }

        // Lưu người dùng đã cập nhật vào database
        User updated = userRepository.save(user);

        // Trả về thông tin người dùng đã cập nhật dưới dạng UserDTO
        return userMapper.toDTO(updated);
    }
}
