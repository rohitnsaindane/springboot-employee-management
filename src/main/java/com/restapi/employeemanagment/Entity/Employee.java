package com.restapi.employeemanagment.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "EmployeeManagement")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @Column(name = "emp_name")
    private String name;

    @Column(name = "emp_email")
    private String email;

    @Column(name = "emp_department")
    private String department;

    @Column(name = "emp_salary")
    private Double Salary;

    @Column(name = "emp_city")
    private String city;
}
