package com.example.Project1.search.service;

import com.example.Project1.dto.EmployeeResponseDTO;
import com.example.Project1.search.document.EmployeeDocument;
import com.example.Project1.search.repository.EmployeeSearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeSearchService {

    @Autowired
    private EmployeeSearchRepository employeeSearchRepository;

    public List<EmployeeResponseDTO> searchByName(String name) {
        return employeeSearchRepository.searchByEmployeeName(name)
                .stream()
                .map(this::map)
                .toList();
    }

    public List<EmployeeResponseDTO> searchByDepartment(String departmentName) {
        return employeeSearchRepository.searchByDepartmentSmart(departmentName)
                .stream()
                .map(this::map)
                .toList();
    }

    private EmployeeResponseDTO map(EmployeeDocument e) {
        return new EmployeeResponseDTO(
                e.getEmployeeId(),
                e.getName(),
                e.getEmail(),
                null,
                null,
                e.getDepartmentName()
        );
    }
}
