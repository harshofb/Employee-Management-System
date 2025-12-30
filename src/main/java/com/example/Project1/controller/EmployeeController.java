package com.example.Project1.controller;

import com.example.Project1.dto.EmployeeRequestDTO;
import com.example.Project1.dto.EmployeeResponseDTO;
import com.example.Project1.services.EmployeeServices;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeServices employeeServices;

    public EmployeeController(EmployeeServices employeeServices) {
        this.employeeServices = employeeServices;
    }

    // POST employee
    @PostMapping("/add")
    public EmployeeResponseDTO createEmployee(@RequestBody EmployeeRequestDTO dto) {
        return employeeServices.createEmployee(dto);
    }

    // GET all employees
    @GetMapping("/get-all-employee")
    public List<EmployeeResponseDTO> getAllEmployees() {
        return employeeServices.getAllEmployees();
    }

    // GET employee by id
    @GetMapping("/get-employee-by-id/{eid}")
    public EmployeeResponseDTO getEmployeeById(@PathVariable Integer eid) {
        return employeeServices.getEmployeeById(eid);
    }

    // GET employees by department id
    @GetMapping("/all-employee-of-department/{deptId}")
    public List<EmployeeResponseDTO> getEmployeesByDepartment(@PathVariable Integer deptId) {
        return employeeServices.getEmployeesByDepartmentId(deptId);
    }

    // GET employee by name
    @GetMapping("/get-employee-by-name/{name}")
    public List<EmployeeResponseDTO> getEmployeeByName(@PathVariable String name) {
        return employeeServices.getEmployeesByName(name);
    }

    // GET employees by department name
    @GetMapping("/get-employees-by-department-name/{departmentName}")
    public List<EmployeeResponseDTO> getEmployeesByDepartmentName(
            @PathVariable String departmentName) {
        return employeeServices.getEmployeesByDepartmentName(departmentName);
    }
}
