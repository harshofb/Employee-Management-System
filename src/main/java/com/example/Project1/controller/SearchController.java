package com.example.Project1.controller;

import com.example.Project1.dto.DepartmentResponseDTO;
import com.example.Project1.dto.EmployeeResponseDTO;
import com.example.Project1.search.repository.DepartmentSearchRepository;
//import com.example.Project1.search.repository.EmployeeSearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private  DepartmentSearchRepository departmentSearchRepository;
//    @Autowired
//    private  EmployeeSearchRepository employeeSearchRepository;

//    public SearchController(DepartmentSearchRepository departmentSearchRepository,
//                            EmployeeSearchRepository employeeSearchRepository) {
//        this.departmentSearchRepository = departmentSearchRepository;
//        this.employeeSearchRepository = employeeSearchRepository;
//    }

    @GetMapping("/department")
    public List<DepartmentResponseDTO> searchDepartment(@RequestParam String name) {

        return departmentSearchRepository
                .smartSearch(name)
                .stream()
                .map(d -> new DepartmentResponseDTO(
                        d.getDepartmentId(),
                        d.getDepartmentName()
                ))
                .toList();
    }


//    @GetMapping("/employee")
//    public List<EmployeeResponseDTO> searchEmployee(@RequestParam String name) {
//        return employeeSearchRepository
//                .findByNameContainingIgnoreCase(name)
//                .stream()
//                .map(e -> new EmployeeResponseDTO(
//                        e.getEmployeeId(),
//                        e.getName(),
//                        null,
//                        null,
//                        null,
//                        e.getDepartmentName()
//                ))
//                .toList();
//    }

//    @GetMapping("/employee-by-department")
//    public List<EmployeeResponseDTO> employeesByDepartment(@RequestParam String department) {
//        return employeeSearchRepository
//                .findByDepartmentName(department)
//                .stream()
//                .map(e -> new EmployeeResponseDTO(
//                        e.getEmployeeId(),
//                        e.getName(),
//                        null,
//                        null,
//                        null,
//                        e.getDepartmentName()
//                ))
//                .toList();
//    }
}
