package com.example.Project1.services;

import com.example.Project1.dto.EmployeeRequestDTO;
import com.example.Project1.dto.EmployeeResponseDTO;
import com.example.Project1.entity.Department;
import com.example.Project1.entity.Employee;
import com.example.Project1.repository.DepartmentRepository;
import com.example.Project1.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServices {

    @Autowired
    private  EmployeeRepository employeeRepository;
    @Autowired
    private  DepartmentRepository departmentRepository;

//    public EmployeeServices(EmployeeRepository employeeRepository,
//                            DepartmentRepository departmentRepository) {
//        this.employeeRepository = employeeRepository;
//        this.departmentRepository = departmentRepository;
//    }

    // POST employee → clear related caches
    @CacheEvict(
            value = { "employees", "employee", "employeesByDepartment" },
            allEntries = true
    )
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO dto) {

        Department department = departmentRepository.findById(dto.getDepartmentId())
                .orElseThrow(() ->
                        new RuntimeException("Department not found with id: " + dto.getDepartmentId()));

        Employee employee = new Employee();
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setJoiningDate(dto.getJoiningDate());
        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);
        return mapToResponseDTO(savedEmployee);
    }

    // GET all employees → cached
    @Cacheable("employees")
    public List<EmployeeResponseDTO> getAllEmployees() {
        System.out.println("Fetching all employees from DB...");
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    // GET employee by id → cached
    @Cacheable(value = "employee", key = "#eid")
    public EmployeeResponseDTO getEmployeeById(Integer eid) {
        System.out.println("Fetching employee by id from DB...");
        Employee employee = employeeRepository.findById(eid)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found with id: " + eid));

        return mapToResponseDTO(employee);
    }

    // GET employees by department id → cached
    @Cacheable(value = "employeesByDepartment", key = "#deptId")
    public List<EmployeeResponseDTO> getEmployeesByDepartmentId(Integer deptId) {

        System.out.println("Fetching employees by department from DB...");

        if (!departmentRepository.existsById(deptId)) {
            throw new RuntimeException("Department not found with id: " + deptId);
        }

        return employeeRepository.findByDepartment_DepartmentId(deptId)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

//    searching by name of employee
    @Cacheable(value = "employeesByName", key = "#name")
    public List<EmployeeResponseDTO> getEmployeesByName(String name) {

        System.out.println("Fetching employees by name from DB...");

        List<Employee> employees = employeeRepository.findByNameIgnoreCase(name);

        if (employees.isEmpty()) {
            throw new RuntimeException("No employee found with name: " + name);
        }

        return employees.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }



//    get employee by department name
    @Cacheable(value = "employeesByDepartmentName", key = "#departmentName")
    public List<EmployeeResponseDTO> getEmployeesByDepartmentName(String departmentName) {

        System.out.println("Fetching employees by department name from DB...");

        List<Employee> employees =
                employeeRepository.findByDepartment_DepartmentNameIgnoreCase(departmentName);

        if (employees.isEmpty()) {
            throw new RuntimeException(
                    "No employees found for department: " + departmentName);
        }

        return employees.stream()
                .map(this::mapToResponseDTO)
                .toList();
    }



    // Mapper
    private EmployeeResponseDTO mapToResponseDTO(Employee employee) {
        return new EmployeeResponseDTO(
                employee.getEmployeeId(),
                employee.getName(),
                employee.getEmail(),
                employee.getJoiningDate(),
                employee.getDepartment().getDepartmentId(),
                employee.getDepartment().getDepartmentName()
        );
    }
}
