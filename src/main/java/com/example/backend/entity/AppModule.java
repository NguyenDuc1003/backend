package com.example.backend.entity;

import jakarta.persistence.*;
import com.example.backend.entity.Permission; // ✅ Đúng
import java.util.Set;

@Entity
@Table(name = "module", uniqueConstraints = @UniqueConstraint(columnNames = "name"))
public class AppModule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "module") // mappedBy phải là tên property ở Permission.java
    private Set<Permission> permissions;


    // Constructors, Getters, Setters
    public AppModule() {}

    public AppModule(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Permission> getPermissions() {
        return permissions;
    }

    public void setPermissions(Set<Permission> permissions) {
        this.permissions = permissions;
    }
    @Transient
    public int getPermissionCount() {
        return permissions != null ? permissions.size() : 0;
    }

    @Transient
    public int getRoleCount() {
        if (permissions == null) return 0;

        return permissions.stream()
                .flatMap(permission -> permission.getRolePermissions().stream())
                .map(RolePermission::getRole) // lấy Role từ RolePermission
                .distinct()
                .toList()
                .size();
    }

}
