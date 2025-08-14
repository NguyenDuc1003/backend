package com.example.backend.dto;

import java.util.List;

import com.example.backend.entity.Company;
import com.example.backend.entity.Department;
import com.example.backend.entity.Team;
import com.example.backend.entity.User;

public class CompanyDetailsDTO {
        private Company company;
        private List<Department> departments;
        private List<Team> teams;
        private List<User> users;
        
        public CompanyDetailsDTO() {}
        
        public CompanyDetailsDTO(Company company, List<Department> departments,
                                 List<Team> teams, List<User> users) {
            this.company = company;
            this.departments = departments;
            this.teams = teams;
            this.users = users;
        }
        
        // Getters and setters
        public Company getCompany() { return company; }
        public void setCompany(Company company) { this.company = company; }
        
        public List<Department> getDepartments() { return departments; }
        public void setDepartments(List<Department> departments) { this.departments = departments; }
        
        public List<Team> getTeams() { return teams; }
        public void setTeams(List<Team> teams) { this.teams = teams; }
        
        public List<User> getUsers() { return users; }
        public void setUsers(List<User> users) { this.users = users; }
    }
