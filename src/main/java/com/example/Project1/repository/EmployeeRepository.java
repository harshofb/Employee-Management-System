package com.example.Project1.repository;

import com.example.Project1.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.List;

//@Repository
//public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
//
//    List<Employee> findByDepartment_DepartmentId(Integer departmentId);
//}

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    List<Employee> findByNameIgnoreCase(String name);
    List<Employee> findByDepartment_DepartmentId(Integer departmentId);

    List<Employee> findByDepartment_DepartmentNameIgnoreCase(String departmentName);
}
