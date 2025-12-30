package com.example.Project1.controller;

import com.example.Project1.dto.DepartmentRequestDTO;
import com.example.Project1.dto.DepartmentResponseDTO;
import com.example.Project1.services.DepartmentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    @Autowired
    private final DepartmentServices departmentServices;

    public DepartmentController(DepartmentServices departmentServices) {
        this.departmentServices = departmentServices;
    }

    // POST: create department
    @PostMapping("/add-new-department")
    public DepartmentResponseDTO createDepartment(
            @RequestBody DepartmentRequestDTO requestDTO) {

        return departmentServices.createDepartment(requestDTO);
    }

    // GET: all departments
    @GetMapping("/get-departments")
    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentServices.getAllDepartments();
    }

    // GET: department by id
    @GetMapping("/get-department-by-id/{did}")
    public DepartmentResponseDTO getDepartmentById(@PathVariable Integer did) {
        return departmentServices.getDepartmentById(did);
    }

//    GEt: by department name
    @GetMapping("/get-department-by-name/{name}")
    public DepartmentResponseDTO getDepartmentByName(@PathVariable String name) {
        return departmentServices.getDepartmentByName(name);
    }


}
