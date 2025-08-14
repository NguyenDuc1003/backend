package com.example.backend.repository;

import com.example.backend.entity.RolePermission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RolePermissionRepository extends JpaRepository<RolePermission, Long> {
    @Query("SELECT DISTINCT rp.role.id FROM RolePermission rp")
    List<Long> findDistinctRoleIds();

    @Query("SELECT rp.permission.id FROM RolePermission rp WHERE rp.role.id = :roleId")
    List<Long> findPermissionIdsByRoleId(@Param("roleId") Long roleId);
}
