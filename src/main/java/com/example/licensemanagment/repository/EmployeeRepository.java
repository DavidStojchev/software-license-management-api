package com.example.licensemanagment.repository;

import com.example.licensemanagment.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    Page<Employee> findByDeletedAtIsNull(Pageable pageable);
}