package com.example.backend.repository;

import com.example.backend.entity.UserDepartments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserDepartmentRepository extends JpaRepository<UserDepartments, Long> {
    Void deleteByUserId(Long userId);
}
