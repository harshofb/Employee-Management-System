//package com.example.Project1.search.repository;
//
//import com.example.Project1.search.document.EmployeeDocument;
//import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
//
//import java.util.List;
//
//public interface EmployeeSearchRepository
//        extends ElasticsearchRepository<EmployeeDocument, Integer> {
//
//    List<EmployeeDocument> findByNameContainingIgnoreCase(String name);
//
//    List<EmployeeDocument> findByDepartmentName(String departmentName);
//}
