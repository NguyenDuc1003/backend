package com.example.backend.service;

import com.example.backend.dto.AppModuleDTO;

import java.util.List;

public interface AppModuleService {
    AppModuleDTO createModule(AppModuleDTO moduleDTO);

    List<AppModuleDTO> getAllModules();

    AppModuleDTO getModuleById(Long id);

    AppModuleDTO updateModule(Long id, AppModuleDTO moduleDTO);

    void deleteModule(Long id);
}
