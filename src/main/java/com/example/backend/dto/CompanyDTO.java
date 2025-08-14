package com.example.backend.dto;

import java.time.LocalDateTime;
import java.util.List;

public class CompanyDTO {

    private Long companyId;
    private String companyName;
    private String address;
    private String phone;
    private String description;
    private String logo;
    private String website;
    private String email;
    private LocalDateTime workinghoursstart;
    private LocalDateTime workinghoursend;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String currency;
    private String timezone;
    private List<DepartmentDTO> department;
    private List<ProjectDTO> projects;
    private List<JobGroupDTO> jobGroups;

    public CompanyDTO() {
    }

    public CompanyDTO(Long companyId, String companyName, String address, String phone, String description, String logo, String website, String email, LocalDateTime workinghoursstart, LocalDateTime workinghoursend, LocalDateTime createdAt, LocalDateTime updatedAt, String currency, String timezone, List<DepartmentDTO> department, List<ProjectDTO> projects, List<JobGroupDTO> jobGroups) {
        this.companyId = companyId;
        this.companyName = companyName;
        this.address = address;
        this.phone = phone;
        this.description = description;
        this.logo = logo;
        this.website = website;
        this.email = email;
        this.workinghoursstart = workinghoursstart;
        this.workinghoursend = workinghoursend;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.currency = currency;
        this.timezone = timezone;
        this.department = department;
        this.projects = projects;
        this.jobGroups = jobGroups;
    }

    public Long getCompanyId() {
        return companyId;
    }

    public CompanyDTO setCompanyId(Long companyId) {
        this.companyId = companyId;
        return this;
    }

    public String getCompanyName() {
        return companyName;
    }

    public CompanyDTO setCompanyName(String companyName) {
        this.companyName = companyName;
        return this;
    }

    public String getAddress() {
        return address;
    }

    public CompanyDTO setAddress(String address) {
        this.address = address;
        return this;
    }

    public String getPhone() {
        return phone;
    }

    public CompanyDTO setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public String getDescription() {
        return description;
    }

    public CompanyDTO setDescription(String description) {
        this.description = description;
        return this;
    }

    public String getLogo() {
        return logo;
    }

    public CompanyDTO setLogo(String logo) {
        this.logo = logo;
        return this;
    }

    public String getWebsite() {
        return website;
    }

    public CompanyDTO setWebsite(String website) {
        this.website = website;
        return this;
    }

    public String getEmail() {
        return email;
    }

    public CompanyDTO setEmail(String email) {
        this.email = email;
        return this;
    }

    public LocalDateTime getWorkinghoursstart() {
        return workinghoursstart;
    }

    public CompanyDTO setWorkinghoursstart(LocalDateTime workinghoursstart) {
        this.workinghoursstart = workinghoursstart;
        return this;
    }

    public LocalDateTime getWorkinghoursend() {
        return workinghoursend;
    }

    public CompanyDTO setWorkinghoursend(LocalDateTime workinghoursend) {
        this.workinghoursend = workinghoursend;
        return this;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public CompanyDTO setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public CompanyDTO setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public String getCurrency() {
        return currency;
    }

    public CompanyDTO setCurrency(String currency) {
        this.currency = currency;
        return this;
    }

    public String getTimezone() {
        return timezone;
    }

    public CompanyDTO setTimezone(String timezone) {
        this.timezone = timezone;
        return this;
    }

    public List<DepartmentDTO> getDepartment() {
        return department;
    }

    public CompanyDTO setDepartment(List<DepartmentDTO> department) {
        this.department = department;
        return this;
    }
    public List<ProjectDTO> getProjects() {
        return projects;
    }
    public CompanyDTO setProjects(List<ProjectDTO> projects) {
        this.projects = projects;
        return this;
    }
    
    public List<JobGroupDTO> getJobGroups() {
        return jobGroups;
    }
    
    public CompanyDTO setJobGroups(List<JobGroupDTO> jobGroups) {
        this.jobGroups = jobGroups;
        return this;
    }
}
