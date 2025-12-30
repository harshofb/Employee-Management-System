package com.example.Project1.services;

import com.example.Project1.dto.DepartmentRequestDTO;
import com.example.Project1.dto.DepartmentResponseDTO;
import com.example.Project1.entity.Department;
import com.example.Project1.repository.DepartmentRepository;
import com.example.Project1.search.service.SearchSyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
public class DepartmentServices {

    @Autowired
    private  DepartmentRepository departmentRepository;
    @Autowired
    private  SearchSyncService searchSyncService;


    // CREATE department → clear cache
    @CacheEvict(value = "departments", allEntries = true)
    @Transactional
    public DepartmentResponseDTO createDepartment(DepartmentRequestDTO requestDTO) {

        if (departmentRepository.existsByDepartmentName(requestDTO.getDepartmentName())) {
            throw new RuntimeException("Department name already exists");
        }

        Department department = new Department();
        department.setDepartmentName(requestDTO.getDepartmentName());

        // save to DB
        Department saved = departmentRepository.save(department);

        // sync to Elasticsearch------>>>>
        searchSyncService.syncDepartment(saved);

        return new DepartmentResponseDTO(
                saved.getDepartmentId(),
                saved.getDepartmentName()
        );
    }

    // GET ALL departments → cached
    @Cacheable(value = "departments")
    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(d -> new DepartmentResponseDTO(
                        d.getDepartmentId(),
                        d.getDepartmentName()
                ))
                .toList();
    }

    // GET department by ID → cached
    @Cacheable(value = "department", key = "#did")
    public DepartmentResponseDTO getDepartmentById(Integer did) {

        Department department = departmentRepository.findById(did)
                .orElseThrow(() ->
                        new RuntimeException("Department not found with id: " + did));

        return new DepartmentResponseDTO(
                department.getDepartmentId(),
                department.getDepartmentName()
        );
    }

    // GET department by name → cached
    @Cacheable(value = "departmentByName", key = "#name")
    public DepartmentResponseDTO getDepartmentByName(String name) {

        Department department = departmentRepository
                .findByDepartmentName(name)
                .orElseThrow(() ->
                        new RuntimeException("Department not found with name: " + name));

        return new DepartmentResponseDTO(
                department.getDepartmentId(),
                department.getDepartmentName()
        );
    }

    // INTERNAL use
    public Department getDepartmentEntityById(Integer did) {
        return departmentRepository.findById(did)
                .orElseThrow(() ->
                        new RuntimeException("Department not found with id: " + did));
    }
}
