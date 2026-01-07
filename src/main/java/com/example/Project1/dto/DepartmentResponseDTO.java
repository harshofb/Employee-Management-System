package com.example.Project1.dto;

import java.io.Serializable;

public class DepartmentResponseDTO implements Serializable {

    private Integer departmentId;
    private String departmentName;

    public DepartmentResponseDTO(Integer departmentId, String departmentName) {
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }
}
