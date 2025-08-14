package com.example.backend.controller;

import com.example.backend.dto.AppModuleDTO;
import com.example.backend.service.AppModuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/modules")
public class AppModuleController {

    @Autowired
    private AppModuleService moduleService;

    @PostMapping
    public ResponseEntity<AppModuleDTO> createModule(@RequestBody AppModuleDTO moduleDTO) {
        return ResponseEntity.ok(moduleService.createModule(moduleDTO));
    }

    @GetMapping
    public ResponseEntity<List<AppModuleDTO>> getAllModules() {
        return ResponseEntity.ok(moduleService.getAllModules());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AppModuleDTO> getModuleById(@PathVariable Long id) {
        return ResponseEntity.ok(moduleService.getModuleById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AppModuleDTO> updateModule(@PathVariable Long id,
            @RequestBody AppModuleDTO moduleDTO) {
        return ResponseEntity.ok(moduleService.updateModule(id, moduleDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteModule(@PathVariable Long id) {
        moduleService.deleteModule(id);
        return ResponseEntity.ok().build();
    }
}
