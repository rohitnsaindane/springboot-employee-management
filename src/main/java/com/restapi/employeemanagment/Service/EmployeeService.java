package com.restapi.employeemanagment.Service;

import com.restapi.employeemanagment.dto.AddEmployeeDto;
import com.restapi.employeemanagment.dto.EmployeeDto;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

public interface EmployeeService {
    List<EmployeeDto> getAllEmployees();

    EmployeeDto createNewEmployee(AddEmployeeDto addEmployeeDto);

    EmployeeDto getEmployeeById(Long id);

    void deleteEmployeeById(Long id);

    EmployeeDto updateEmployee(Long id, AddEmployeeDto addEmployeeDto);

    EmployeeDto updatePartialEmployee(Long id, Map<String, Object> fieldUpdate);
}
