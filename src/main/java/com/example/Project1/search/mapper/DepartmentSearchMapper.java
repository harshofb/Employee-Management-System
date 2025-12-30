package com.example.Project1.search.mapper;

import com.example.Project1.entity.Department;
import com.example.Project1.search.document.DepartmentDocument;
import org.springframework.stereotype.Component;

@Component
public class DepartmentSearchMapper {

    public DepartmentDocument toDocument(Department department) {
        return new DepartmentDocument(
                department.getDepartmentId(),
                department.getDepartmentName()
        );
    }
}
