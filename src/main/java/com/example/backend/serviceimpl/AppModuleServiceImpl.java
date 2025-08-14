package com.example.backend.serviceimpl;

import com.example.backend.dto.AppModuleDTO;
import com.example.backend.entity.AppModule;
import com.example.backend.mapper.AppModuleMapper;
import com.example.backend.repository.AppModuleRepository;
import com.example.backend.service.AppModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AppModuleServiceImpl implements AppModuleService {

    @Autowired
    private AppModuleRepository moduleRepository;

    @Override
    @Transactional
    public AppModuleDTO createModule(AppModuleDTO moduleDTO) {
        AppModule module = new AppModule();
        module.setName(moduleDTO.getName());
        AppModule savedModule = moduleRepository.save(module);
        return AppModuleMapper.toDto(savedModule);
    }

    @Override
    public List<AppModuleDTO> getAllModules() {
        return moduleRepository.findAll().stream()
                .map(AppModuleMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public AppModuleDTO getModuleById(Long id) {
        AppModule module = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy module với ID: " + id));
        return AppModuleMapper.toDto(module);
    }

    @Override
    @Transactional
    public AppModuleDTO updateModule(Long id, AppModuleDTO moduleDTO) {
        AppModule module = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy module với ID: " + id));
        module.setName(moduleDTO.getName());
        AppModule updatedModule = moduleRepository.save(module);
        return AppModuleMapper.toDto(updatedModule);
    }

    @Override
    @Transactional
    public void deleteModule(Long id) {
        AppModule module = moduleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy module với ID: " + id));
        if (!module.getPermissions().isEmpty()) {
            throw new RuntimeException("Không thể xóa module vì vẫn còn quyền liên kết.");
        }
        moduleRepository.delete(module);
    }
}
