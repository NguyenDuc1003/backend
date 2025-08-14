package com.example.backend.entity;

import jakarta.persistence.*;

import java.util.Set;

@Entity
@Table(name = "permissions")
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String code;
    private String description;

    @ManyToOne(optional = false)
    @JoinColumn(name = "module_id")
    private AppModule module;
    @Column(name = "type")
    private String type;
    @OneToMany(mappedBy = "permission", fetch = FetchType.LAZY)
    private Set<RolePermission> rolePermissions;

    public Permission() {}

    public Permission(Long id, String description, Set<RolePermission> rolePermissions, String code,
            AppModule module) {
        this.id = id;
        this.description = description;
        this.rolePermissions = rolePermissions;
        this.code = code;
        this.module = module;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    public AppModule getModule() {
        return module;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setModule(AppModule module) {
        this.module = module;
    }

    public Set<RolePermission> getRolePermissions() {
        return rolePermissions;
    }
    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    public void setRolePermissions(Set<RolePermission> rolePermissions) {
        this.rolePermissions = rolePermissions;
    }
}
