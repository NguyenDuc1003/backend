package com.example.backend.serviceimpl;

import com.example.backend.dto.DepartmentDTO;
import com.example.backend.entity.Company;
import com.example.backend.entity.Department;
import com.example.backend.mapper.DepartmentMapper;
import com.example.backend.repository.CompanyRepository;
import com.example.backend.repository.DepartmentRepository;
import com.example.backend.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private DepartmentMapper departmentMapper;
    @Autowired
    private CompanyRepository companyRepository;
    @Override
    public DepartmentDTO createDepartment(DepartmentDTO departmentDTO) {
        if (departmentRepository.existsByDepartmentName(departmentDTO.getDepartmentName())) {
            throw new RuntimeException("Department already exists with name: " + departmentDTO.getDepartmentName());
        }

        // Lấy company từ companyId
        Company company = companyRepository.findById(departmentDTO.getCompanyId())
                .orElseThrow(() -> new RuntimeException("Company not found with id: " + departmentDTO.getCompanyId()));

        Department department = departmentMapper.toEntity(departmentDTO);
        department.setCompany(company); // Quan trọng!

        Department savedDepartment = departmentRepository.save(department);
        return departmentMapper.toDTO(savedDepartment);
    }


    @Override
    public DepartmentDTO updateDepartment(Long departmentId, DepartmentDTO departmentDTO) {
        Department existingDepartment = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        // MapStruct hỗ trợ cập nhật vào entity có sẵn
        departmentMapper.updateEntityFromDTO(departmentDTO, existingDepartment);

        // Nếu cần set company
        if (departmentDTO.getCompanyId() != null) {
            Company company = companyRepository.findById(departmentDTO.getCompanyId())
                    .orElseThrow(() -> new RuntimeException("Company not found with id: " + departmentDTO.getCompanyId()));
            existingDepartment.setCompany(company);
        }

        Department updatedDepartment = departmentRepository.save(existingDepartment);
        return departmentMapper.toDTO(updatedDepartment);
    }


    @Override
    public void deleteDepartment(Long departmentId) {
        if (!departmentRepository.existsByDepartmentId(departmentId)) {
            throw new RuntimeException("Department not found with id: " + departmentId);
        }
        departmentRepository.deleteByDepartmentId(departmentId);

    }

    @Override
    public DepartmentDTO getDepartmentById(Long departmentId) {
           Department department = departmentRepository.findById(departmentId)
                     .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));
           return departmentMapper.toDTO(department);
    }

    @Override
    public List<DepartmentDTO> getAllDepartments() {
        List<Department>departments = departmentRepository.findAll();
        return departmentMapper.toDTOList(departments);
    }
    @Override
    public DepartmentDTO getDepartmentDetails(Long departmentId) {
        Department department = departmentRepository.findByDepartmentIdWithCompanyAndTeamsAndUsers(departmentId);
        if (department == null) {
            throw new RuntimeException("Department not found with id: " + departmentId);
        }
        return departmentMapper.toDTO(department);
    }
}
