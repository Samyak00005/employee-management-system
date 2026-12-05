package com.samyak.employee_management_system.service;

import com.samyak.employee_management_system.entity.Department;
import com.samyak.employee_management_system.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    // 1. Add Department
    public Department addDepartment(Department department) {
        return departmentRepository.save(department);
    }

    // 2. Get All Departments
    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    // 3. Get Department By ID
    public Department getDepartmentById(Long id) {
        return departmentRepository.findById(id).orElse(null);
    }

    // 4. Update Department
    public Department updateDepartment(Long id, Department department) {

        Department existingDepartment =
                departmentRepository.findById(id).orElse(null);

        if (existingDepartment != null) {

            existingDepartment.setDepartmentName(
                    department.getDepartmentName()
            );

            existingDepartment.setDescription(
                    department.getDescription()
            );

            return departmentRepository.save(existingDepartment);
        }

        return null;
    }

    // 5. Delete Department
    public String deleteDepartment(Long id) {

        departmentRepository.deleteById(id);

        return "Department with id: " + id + " has been deleted";
    }
}
