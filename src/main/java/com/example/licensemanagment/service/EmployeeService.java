package com.example.licensemanagment.service;

import com.example.licensemanagment.dto.EmployeeRequest;
import com.example.licensemanagment.dto.EmployeeResponse;
import com.example.licensemanagment.entity.Employee;
import com.example.licensemanagment.exception.ResourceNotFoundException;
import com.example.licensemanagment.repository.EmployeeRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final AuditLogService auditLogService;

    public EmployeeService(EmployeeRepository employeeRepository,
                           AuditLogService auditLogService) {
        this.employeeRepository = employeeRepository;
        this.auditLogService = auditLogService;
    }

    public EmployeeResponse createEmployee(EmployeeRequest request) {
        Employee employee = new Employee(
                request.getFullName(),
                request.getEmail(),
                request.getDepartment()
        );

        Employee savedEmployee = employeeRepository.save(employee);

        auditLogService.log(
                "Employee",
                savedEmployee.getId(),
                "CREATE_EMPLOYEE",
                "Created employee: " + savedEmployee.getFullName()
        );

        return mapToResponse(savedEmployee);
    }

    public Page<EmployeeResponse> getAllEmployees(Pageable pageable) {
        return employeeRepository.findByDeletedAtIsNull(pageable)
                .map(this::mapToResponse);
    }

    public EmployeeResponse getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .filter(e -> e.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        return mapToResponse(employee);
    }

    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .filter(e -> e.getDeletedAt() == null)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        employee.setDeletedAt(LocalDateTime.now());
        employeeRepository.save(employee);

        auditLogService.log(
                "Employee",
                employee.getId(),
                "DELETE_EMPLOYEE",
                "Soft deleted employee: " + employee.getFullName()
        );
    }

    private EmployeeResponse mapToResponse(Employee employee) {
        return new EmployeeResponse(
                employee.getId(),
                employee.getFullName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getCreatedAt(),
                employee.getUpdatedAt()
        );
    }
}