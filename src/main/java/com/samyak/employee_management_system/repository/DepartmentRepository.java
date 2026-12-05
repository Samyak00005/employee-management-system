package com.samyak.employee_management_system.repository;

import com.samyak.employee_management_system.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository
        extends JpaRepository<Department, Long> {

}
