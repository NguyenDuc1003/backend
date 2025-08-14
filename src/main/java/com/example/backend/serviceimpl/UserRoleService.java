package com.example.backend.serviceimpl;
import com.example.backend.entity.Role;
import com.example.backend.entity.User;
import com.example.backend.entity.User_Role;
import com.example.backend.repository.RoleRepository;
import com.example.backend.repository.UserRepository;
import com.example.backend.repository.UserRoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserRoleService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRoleRepository userRoleRepository;

    @Transactional
    public void assignRoleToUser(Long userId, Long roleId) throws Exception {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new Exception("User not found"));
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new Exception("Role not found"));

        boolean exists = userRoleRepository.findByUserIdAndRoleId(userId, roleId).isPresent();
        if (exists) {
            throw new Exception("Role already assigned to user");
        }

        User_Role userRole = new User_Role();
        userRole.setUser(user);
        userRole.setRole(role);

        userRoleRepository.save(userRole);
    }

    @Transactional
    public void removeRoleFromUser(Long userId, Long roleId) throws Exception {
        User_Role userRole = userRoleRepository.findByUserIdAndRoleId(userId, roleId)
                .orElseThrow(() -> new Exception("Role assignment not found"));
        userRoleRepository.delete(userRole);
    }
}
