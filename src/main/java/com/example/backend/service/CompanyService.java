package com.example.backend.service;

import com.example.backend.dto.CompanyDTO;

import java.util.List;

public interface CompanyService {

    CompanyDTO getCompanyDetails(Long companyId);
    CompanyDTO createCompany(CompanyDTO companyDTO);
    CompanyDTO updateCompany(Long companyId,CompanyDTO companyDTO);
    void deleteCompany(Long CompanyId);
    List<CompanyDTO> getAllCompany();
}
