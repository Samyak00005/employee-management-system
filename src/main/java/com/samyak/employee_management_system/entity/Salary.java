package com.samyak.employee_management_system.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "salaries")
public class Salary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double basicSalary;

    private Double allowances;

    private Double deductions;

    private Double netSalary;

    // One to One relationship means 1 employee ki 1 hi salary hogi.
    @OneToOne
    @JoinColumn(name = "employee_id", unique = true)
    private Employee employee;
}
