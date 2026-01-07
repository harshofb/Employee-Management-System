package com.example.Project1.search.service;

import com.example.Project1.dto.DepartmentResponseDTO;
import com.example.Project1.search.document.DepartmentDocument;
import com.example.Project1.search.repository.DepartmentSearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentSearchService {

    @Autowired
    private DepartmentSearchRepository departmentSearchRepository;

    public List<DepartmentResponseDTO> searchByName(String name) {
        return departmentSearchRepository.smartSearch(name)
                .stream()
                .map(this::map)
                .toList();
    }

    private DepartmentResponseDTO map(DepartmentDocument d) {
        return new DepartmentResponseDTO(
                d.getDepartmentId(),
                d.getDepartmentName()
        );
    }
}
