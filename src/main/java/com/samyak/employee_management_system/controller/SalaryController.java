package com.samyak.employee_management_system.controller;

import com.samyak.employee_management_system.entity.Salary;
import com.samyak.employee_management_system.service.SalaryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salaries")
public class SalaryController {

    @Autowired
    private SalaryService salaryService;

    // Add Salary (Passing the employee ID to update their salary )
    @PostMapping("/employee/{employeeId}")
    public Salary addSalary(@PathVariable Long employeeId,
                            @Valid @RequestBody Salary salary) {
        return salaryService.addSalary(employeeId, salary);
    }

    // Get All Salaries
    @GetMapping
    public List<Salary> getAllSalaries() {
        return salaryService.getAllSalaries();
    }

    // Get Salary By ID
    @GetMapping("/{id}")
    public Salary getSalaryById(@PathVariable Long id) {
        return salaryService.getSalaryById(id);
    }

    // Get Salary By Employee ID
    @GetMapping("/employee/{employeeId}")
    public Salary getSalaryByEmployeeId(@PathVariable Long employeeId) {
        return salaryService.getSalaryByEmployeeId(employeeId);
    }

    // Update Salary
    @PutMapping("/{id}")
    public Salary updateSalary(@PathVariable Long id,
                               @Valid @RequestBody Salary salary) {
        return salaryService.updateSalary(id, salary);
    }

    // Delete Salary
    @DeleteMapping("/{id}")
    public String deleteSalary(@PathVariable Long id) {
        return salaryService.deleteSalary(id);
    }
}
