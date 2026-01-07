package com.example.Project1.search.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Document(indexName = "employees", createIndex = false)
public class EmployeeDocument {

    @Id
    private Integer employeeId;

    private String name;
    private String email;
    private String departmentName;

    public EmployeeDocument() {}

    public EmployeeDocument(Integer employeeId, String name, String email, String departmentName) {
        this.employeeId = employeeId;
        this.name = name;
        this.email = email;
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

    public String getDepartmentName() {
        return departmentName;
    }
}
