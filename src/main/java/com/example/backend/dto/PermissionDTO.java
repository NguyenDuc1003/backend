package com.example.backend.dto;

public class PermissionDTO {
    private Long id;
    private String code;
    private String description;
    private String type;
    private Long moduleId;
    private String moduleName;
    public PermissionDTO() {}



    public PermissionDTO(Long id, String code, String description, Long moduleId, String type, String moduleName) {
        this.id = id;
        this.code = code;
        this.description = description;
        this.moduleId = moduleId;
        this.type = type;
        this.moduleName = moduleName;
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getModuleId() {
        return moduleId;
    }

    public void setModuleId(Long moduleId) {
        this.moduleId = moduleId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getModuleName() {
        return moduleName;
    }

    public void setModuleName(String moduleName) {
        this.moduleName = moduleName;
    }
}
