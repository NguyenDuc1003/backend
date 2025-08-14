package com.example.backend.repository;

import com.example.backend.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface DepartmentRepository extends JpaRepository<Department,Long> {
    @Query("""
    SELECT DISTINCT d FROM Department d
    LEFT JOIN FETCH d.company c
    LEFT JOIN FETCH d.teams t
    LEFT JOIN FETCH d.users du
    WHERE d.departmentId = :departmentId
""")
    Department findByDepartmentIdWithCompanyAndTeamsAndUsers(Long departmentId);

    Boolean existsByDepartmentName(String departmentName); // Kiểm tra tên phòng ban đã tồn tại hay chưa
    void deleteByDepartmentId(Long departmentId);
    // Xoá phòng ban theo departmentId
    Boolean existsByDepartmentId(Long departmentId); // Kiểm tra phòng ban theo departmentId có tồn tại hay không

}
