package com.example.backend.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name = "companies")
public class Company {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long companyId;

    @Column(name = "company_name", nullable = false, unique = true)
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

    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Department> departments = new ArrayList<>();
   
    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Project> projects = new ArrayList<>();

    @OneToMany(mappedBy = "company", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<JobGroup> jobGroup = new ArrayList<>();

    public Company() {
        
    }

    public Company(Long companyId, String companyName, String address, String phone, String description,
                   String logo, String website, String email, LocalDateTime workinghoursstart,
                   LocalDateTime workinghoursend, LocalDateTime createdAt, LocalDateTime updatedAt,
                   String currency, String timezone) {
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
    }

    // ===== Getters and Setters =====

    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDateTime getWorkinghoursstart() {
        return workinghoursstart;
    }

    public void setWorkinghoursstart(LocalDateTime workinghoursstart) {
        this.workinghoursstart = workinghoursstart;
    }

    public LocalDateTime getWorkinghoursend() {
        return workinghoursend;
    }

    public void setWorkinghoursend(LocalDateTime workinghoursend) {
        this.workinghoursend = workinghoursend;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public List<Department> getDepartments() {
        return departments;
    }

    public Company setDepartments(List<Department> departments) {
        this.departments = departments;
        return this;
    }
    
    public List<Project> getProjects() {
        return projects;
    }
    
    public Company setProjects(List<Project> projects) {
        this.projects = projects;
        return this;
    }
}
