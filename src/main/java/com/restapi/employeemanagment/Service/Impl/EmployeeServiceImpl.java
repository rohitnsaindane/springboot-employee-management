package com.restapi.employeemanagment.Service.Impl;

import com.restapi.employeemanagment.Entity.Employee;
import com.restapi.employeemanagment.Repository.EmployeeRepositor;
import com.restapi.employeemanagment.Service.EmployeeService;
import com.restapi.employeemanagment.dto.AddEmployeeDto;
import com.restapi.employeemanagment.dto.EmployeeDto;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepositor employeeRepositor;

    private final ModelMapper modelMapper;

    //get all employees
    @Override
    public List<EmployeeDto> getAllEmployees() {

        List<Employee> employees = employeeRepositor.findAll();

        return employees
                .stream()
                .map(employee -> new EmployeeDto(
                        employee.getId(),
                        employee.getName(),
                        employee.getEmail(),
                        employee.getDepartment(),
                        employee.getSalary(),
                        employee.getCity()
                )).toList();
    }


   //create a new employee
    @Override
    public EmployeeDto createNewEmployee(AddEmployeeDto addEmployeeDto) {
        Employee newEmployee = modelMapper.map(addEmployeeDto, Employee.class);

        Employee employee = employeeRepositor.save(newEmployee);

        //convert employee into employee dto
        return modelMapper.map(employee, EmployeeDto.class);
    }


    //get employee by id
    @Override
    public EmployeeDto getEmployeeById(Long id) {
        Employee employee = employeeRepositor.findById(id).orElseThrow(() -> new IllegalArgumentException("Employee Not Found "+id));

        //convert into employee

        EmployeeDto employeeDto = modelMapper.map(employee, EmployeeDto.class);
        return employeeDto;

        //second way inline
//        return modelMapper.map(employee, EmployeeDto.class);
    }

    @Override
    public void deleteEmployeeById(Long id) {
        if (!employeeRepositor.existsById(id)) {
            throw new IllegalArgumentException("Employee dose not exits "+id);
        } else {
            employeeRepositor.deleteById(id);
        }
    }

    //update data by put
    @Override
    public EmployeeDto updateEmployee(Long id, AddEmployeeDto addEmployeeDto) {

        //first find the id for update
        Employee employee = employeeRepositor.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found: "+id));

        //add the AddEmployeeDto in employee
        modelMapper.map(addEmployeeDto, employee);
        employee = employeeRepositor.save(employee);

        return modelMapper.map(employee, EmployeeDto.class);
    }

    //patch for updating fields
    @Override
    public EmployeeDto updatePartialEmployee(Long id, Map<String, Object> fieldUpdate) {

        //find id
        Employee employee = employeeRepositor.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee Not found: "+id));

        //find each field for update
        fieldUpdate.forEach((field, value) -> {
            if (field.equals("name")) {
                employee.setName((String) value);
            } else if (field.equals("email")) {
                employee.setEmail((String) value);
            } else if (field.equals("department")) {
                employee.setDepartment((String) value);
            } else if (field.equals("salary")) {
                employee.setSalary((Double) value);
            } else if (field.equals("city")) {
                employee.setCity((String) value);
            } else {
                throw new IllegalArgumentException("Error... field not supported");
            }
        });

        Employee savedEmployee = employeeRepositor.save(employee);
        return modelMapper.map(savedEmployee, EmployeeDto.class);
    }

}
