package com.example.backend.repository;

import com.example.backend.entity.Role;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
    @Query("SELECT r FROM Role r LEFT JOIN FETCH r.userRole ur LEFT JOIN FETCH r.rolePermissions rp")
    List<Role> findAllWithRelations();

}
