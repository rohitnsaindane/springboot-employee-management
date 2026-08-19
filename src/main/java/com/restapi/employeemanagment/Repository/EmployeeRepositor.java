package com.restapi.employeemanagment.Repository;

import com.restapi.employeemanagment.Entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepositor extends JpaRepository<Employee, Long> {
}
