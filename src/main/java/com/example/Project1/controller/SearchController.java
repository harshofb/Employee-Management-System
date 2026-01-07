package com.example.Project1.controller;

import com.example.Project1.dto.DepartmentResponseDTO;
import com.example.Project1.dto.EmployeeResponseDTO;
import com.example.Project1.search.service.DepartmentSearchService;
import com.example.Project1.search.service.EmployeeSearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private DepartmentSearchService departmentSearchService;

    @Autowired
    private EmployeeSearchService employeeSearchService;

    // DEPARTMENT SEARCH
    @GetMapping("/department")
    public List<DepartmentResponseDTO> searchDepartment(@RequestParam String name) {
        return departmentSearchService.searchByName(name);
    }

    // EMPLOYEE SEARCH BY NAME
    @GetMapping("/employee/by-name")
    public List<EmployeeResponseDTO> searchEmployeeByName(@RequestParam String name) {
        return employeeSearchService.searchByName(name);
    }

    // EMPLOYEE SEARCH BY DEPARTMENT
    @GetMapping("/employee/by-department")
    public List<EmployeeResponseDTO> searchByDepartment(@RequestParam String departmentName) {
        return employeeSearchService.searchByDepartment(departmentName);
    }
}
