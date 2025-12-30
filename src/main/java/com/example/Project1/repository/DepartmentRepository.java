package com.example.Project1.repository;

import com.example.Project1.entity.Department;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



//@Repository
//public interface DepartmentRepository
//        extends JpaRepository<Department, Integer> {
//
//    boolean existsByDepartmentName(String departmentName);
//}

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    Optional<Department> findByDepartmentName(String departmentName);

    boolean existsByDepartmentName(String departmentName);
}
