package com.example.backend.repository;

import com.example.backend.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    @Query("""
            SELECT DISTINCT c FROM Company c
            LEFT JOIN FETCH c.departments d
            LEFT JOIN FETCH d.teams t
            LEFT JOIN FETCH d.users du
            LEFT JOIN FETCH t.userTeam ut
            LEFT JOIN FETCH ut.user u
            WHERE c.companyId = :companyId
            """)
    Company findByCompanyIdWithDepartmentsAndTeamsAndUsers(Long companyId);
    Boolean existsByCompanyName(String companyName); // Kiểm tra tên công ty đã tồn tại hay chưa
    Void deleteByCompanyId(Long companyId); // Xoá công ty theo companyId
}
