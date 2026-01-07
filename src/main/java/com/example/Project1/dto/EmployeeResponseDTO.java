package com.example.Project1.dto;

import java.io.Serializable;
import java.time.LocalDate;

public class EmployeeResponseDTO implements Serializable {

    private final Integer employeeId;
    private final String name;
    private final String email;
    private final LocalDate joiningDate;
    private final Integer departmentId;
    private final String departmentName;

    public EmployeeResponseDTO(
            Integer employeeId,
            String name,
            String email,
            LocalDate joiningDate,
            Integer departmentId,
            String departmentName
    ) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
        this.joiningDate = joiningDate;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }

    public Integer getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }
}
