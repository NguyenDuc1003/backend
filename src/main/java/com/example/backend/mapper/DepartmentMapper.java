package com.example.backend.mapper;

import com.example.backend.dto.DepartmentDTO;
import com.example.backend.entity.Department;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {TeamMapper.class, UserMapper.class})
public interface DepartmentMapper {

    @Mapping(source = "company.companyId", target = "companyId")
    @Mapping(source = "company.companyName", target = "companyName")
    @Mapping(source = "manager.id", target = "managerId")
    @Mapping(source = "manager.fullName", target = "managerName")
    @Mapping(source = "manager.email", target = "managerEmail")
    DepartmentDTO toDTO(Department department);

    @Mapping(source = "companyId", target = "company.companyId")
    @Mapping(source = "managerId", target = "manager.id")
    Department toEntity(DepartmentDTO departmentDTO);

    List<DepartmentDTO> toDTOList(List<Department> departmentList);

    List<Department> toEntityList(List<DepartmentDTO> departmentDTOList);

    @Mapping(target = "teams", ignore = true) // Không update teams khi PUT
    @Mapping(target = "users", ignore = true) // Không update users khi PUT
    @Mapping(target = "manager", ignore = true) // Không update manager khi PUT
    void updateEntityFromDTO(DepartmentDTO departmentDTO, @MappingTarget Department department);
}
