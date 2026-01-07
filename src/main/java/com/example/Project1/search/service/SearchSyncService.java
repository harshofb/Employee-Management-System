package com.example.Project1.search.service;

import com.example.Project1.entity.Department;
import com.example.Project1.entity.Employee;
import com.example.Project1.search.document.DepartmentDocument;
import com.example.Project1.search.document.EmployeeDocument;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.elasticsearch.core.ElasticsearchOperations;
import org.springframework.stereotype.Service;
import org.springframework.transaction.event.TransactionalEventListener;
import org.springframework.transaction.event.TransactionPhase;

@Service
public class SearchSyncService {

    @Autowired
    private ElasticsearchOperations elasticsearchOperations;

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void syncDepartment(Department department) {

        DepartmentDocument doc = new DepartmentDocument(
                department.getDepartmentId(),
                department.getDepartmentName()
        );

        elasticsearchOperations.save(doc);
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    public void syncEmployee(Employee employee) {

        EmployeeDocument doc = new EmployeeDocument(
                employee.getEmployeeId(),
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment().getDepartmentName()
        );

        elasticsearchOperations.save(doc);
    }
}
