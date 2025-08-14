package com.example.backend.mapper;

import com.example.backend.dto.CompanyDTO;
import com.example.backend.entity.Company;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CompanyMapper {

    @Mapping(target = "department", ignore = true) // Có vẻ như có typo trong DTO
    @Mapping(target = "projects", ignore = true) // Tạm thời ignore để tránh circular dependency  
    @Mapping(target = "jobGroups", ignore = true) // Tạm thời ignore để tránh circular dependency
    CompanyDTO toDTO(Company company);

    @Mapping(target = "departments", ignore = true)
    @Mapping(target = "projects", ignore = true)
    Company toEntity(CompanyDTO companyDTO);

    List<CompanyDTO> toDTOList(List<Company> companyList);
    
    List<Company> toEntityList(List<CompanyDTO> companyDTOList);

    @Mapping(target = "departments", ignore = true)
    @Mapping(target = "projects", ignore = true)
    void updateEntityFromDTO(CompanyDTO companyDTO, @MappingTarget Company company);
}
