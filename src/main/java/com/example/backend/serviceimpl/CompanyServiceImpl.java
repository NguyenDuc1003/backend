package com.example.backend.serviceimpl;

import com.example.backend.dto.CompanyDTO;
import com.example.backend.entity.Company;
import com.example.backend.mapper.CompanyMapper;
import com.example.backend.repository.CompanyRepository;

import com.example.backend.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyServiceImpl implements CompanyService {
    @Autowired
    private CompanyRepository companyRepository;
    @Autowired
    private CompanyMapper companyMapper;

    @Override
    public CompanyDTO getCompanyDetails(Long companyId) {
        Company company = companyRepository.findByCompanyIdWithDepartmentsAndTeamsAndUsers(companyId);
        if(company == null)throw new RuntimeException("Company not found with id: " + companyId);
        return companyMapper.toDTO(company);
    }
    @Override
    public CompanyDTO createCompany(CompanyDTO compapyDTO){
        if (companyRepository.existsByCompanyName(compapyDTO.getCompanyName())) {
            throw new RuntimeException("Company already exists with name: " + compapyDTO.getCompanyName());
        }
        Company company = companyMapper.toEntity(compapyDTO);
        Company savedCompany = companyRepository.save(company);
        return companyMapper.toDTO(savedCompany);
    }
    @Override
    public CompanyDTO updateCompany(Long companyId,CompanyDTO companyDTO){
        Company existingCompany = companyRepository.findById(companyId)
                .orElseThrow(() -> new RuntimeException("Company not found with id: " + companyId));
        Company company = companyMapper.toEntity(companyDTO);
        company.setCompanyId(companyId);
        Company updatedCompany = companyRepository.save(company);
        return companyMapper.toDTO(updatedCompany);
    }
    @Override
    public void deleteCompany(Long companyId){
        if(!companyRepository.existsById(companyId)){
            throw new RuntimeException("Company not found with id: " + companyId);
        }
        companyRepository.deleteByCompanyId(companyId);
    }
    @Override
    public List<CompanyDTO>getAllCompany(){
        List<Company> company = companyRepository.findAll();
        return companyMapper.toDTOList(company);
    }
}
