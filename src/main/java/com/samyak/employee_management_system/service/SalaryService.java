package com.samyak.employee_management_system.service;

import com.samyak.employee_management_system.entity.Employee;
import com.samyak.employee_management_system.entity.Salary;
import com.samyak.employee_management_system.repository.EmployeeRepository;
import com.samyak.employee_management_system.repository.SalaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class SalaryService {

    @Autowired
    private SalaryRepository salaryRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    // Add Salary
    public Salary addSalary(Long employeeId, Salary salary) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employee not found!"
                ));

        if (salaryRepository.findByEmployeeId(employeeId).isPresent()) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Salary already exists for this employee!"
            );
        }

        salary.setEmployee(employee);


        //To calculate the Net salary of the Employee
        double netSalary = salary.getBasicSalary()
                + salary.getAllowances()
                - salary.getDeductions();

        salary.setNetSalary(netSalary);

        return salaryRepository.save(salary);
    }

    // Get All Salaries
    public List<Salary> getAllSalaries() {
        return salaryRepository.findAll();
    }

    // Get Salary By ID
    public Salary getSalaryById(Long id) {
        return salaryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salary not found!"
                ));
    }

    // Get Salary By Employee ID
    public Salary getSalaryByEmployeeId(Long employeeId) {
        return salaryRepository.findByEmployeeId(employeeId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Salary not found for this employee!"
                ));
    }

    // Update Salary
    public Salary updateSalary(Long id, Salary updatedSalary) {

        Salary existingSalary = getSalaryById(id);

        existingSalary.setBasicSalary(updatedSalary.getBasicSalary());
        existingSalary.setAllowances(updatedSalary.getAllowances());
        existingSalary.setDeductions(updatedSalary.getDeductions());

        double netSalary = updatedSalary.getBasicSalary()
                + updatedSalary.getAllowances()
                - updatedSalary.getDeductions();

        existingSalary.setNetSalary(netSalary);

        return salaryRepository.save(existingSalary);
    }

    // Delete Salary
    public String deleteSalary(Long id) {

        Salary salary = getSalaryById(id);
        salaryRepository.delete(salary);

        return "Salary deleted successfully!";
    }
}
