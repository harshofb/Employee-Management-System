package com.example.Project1.search.document;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Document(indexName = "departments", createIndex = false)
public class DepartmentDocument {

    @Id
    private Integer departmentId;

    private String departmentName;

    // REQUIRED by Spring Data Elasticsearch
    public DepartmentDocument() {}

    public DepartmentDocument(Integer departmentId, String departmentName) {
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
