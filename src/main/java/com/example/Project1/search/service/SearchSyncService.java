package com.example.Project1.search.service;

import com.example.Project1.entity.Department;
import com.example.Project1.entity.Employee;
import com.example.Project1.search.document.DepartmentDocument;
//import com.example.Project1.search.document.EmployeeDocument;
import com.example.Project1.search.repository.DepartmentSearchRepository;
//import com.example.Project1.search.repository.EmployeeSearchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Service
public class SearchSyncService {

    @Autowired
    private DepartmentSearchRepository departmentSearchRepository;

//    @Autowired
//    private EmployeeSearchRepository employeeSearchRepository;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void syncDepartment(Department department) {
        DepartmentDocument doc = new DepartmentDocument(
                department.getDepartmentId(),
                department.getDepartmentName()
        );
        departmentSearchRepository.save(doc);
    }
//
//    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
//    public void syncEmployee(Employee employee) {
//        EmployeeDocument doc = new EmployeeDocument(
//                employee.getEmployeeId(),
//                employee.getName(),
//                employee.getEmail(),
//                employee.getDepartment().getDepartmentName()
//        );
//        employeeSearchRepository.save(doc);
//    }
}
