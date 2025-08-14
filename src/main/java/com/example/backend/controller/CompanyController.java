package com.example.backend.controller;

import com.example.backend.dto.CompanyDTO;
import com.example.backend.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/companies")
public class CompanyController {
    @Autowired
    private CompanyService companyService;

    @GetMapping("/{companyId}")
    public ResponseEntity<CompanyDTO> getCompanyDetails(@PathVariable Long companyId) {
        CompanyDTO companyDetails = companyService.getCompanyDetails(companyId);
        return ResponseEntity.ok(companyDetails);
    }

    @PostMapping
    public ResponseEntity<CompanyDTO>createCompany(@RequestBody CompanyDTO companyDTO){
        CompanyDTO createdCompany = companyService.createCompany(companyDTO);
        return ResponseEntity.ok().body(createdCompany);
    }
    @PutMapping("/{companyId}")
    public ResponseEntity<CompanyDTO>updateCompany(@PathVariable Long companyId, @RequestBody CompanyDTO companyDTO){
        CompanyDTO updatedCompany = companyService.updateCompany(companyId , companyDTO);
        return ResponseEntity.ok(updatedCompany);
    }
    @DeleteMapping("/{companyId}")
    public ResponseEntity<Void>deleteCompany(@PathVariable Long companyId){
        companyService.deleteCompany(companyId);
        return ResponseEntity.noContent().build();
    }
    @GetMapping
    public ResponseEntity<List<CompanyDTO>>getAllCompany(){
        List<CompanyDTO> company = companyService.getAllCompany();
        return ResponseEntity.ok(company);
    }
}
