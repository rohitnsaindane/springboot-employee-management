package com.restapi.employeemanagment.Controller;

import com.restapi.employeemanagment.Service.EmployeeService;
import com.restapi.employeemanagment.dto.AddEmployeeDto;
import com.restapi.employeemanagment.dto.EmployeeDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employee")
@RequiredArgsConstructor  //it will allow all type of constructor
public class Employee {

    //controller call service layer
    private final EmployeeService employeeService;

    //get all employee
    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getEmployee() {
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    //create employee
    @PostMapping
    public ResponseEntity<EmployeeDto> createNewEmployee(@RequestBody @Valid AddEmployeeDto addEmployeeDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employeeService.createNewEmployee(addEmployeeDto));
    }


    //get employee by id
    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }


    // delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable Long id) {
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.noContent().build();
    }

    //update all object
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable Long id, @RequestBody AddEmployeeDto addEmployeeDto) {
        return ResponseEntity.ok(employeeService.updateEmployee(id, addEmployeeDto));
    }

    //update just failds
    @PatchMapping("/{id}")
    public ResponseEntity<EmployeeDto> updatePartialEmployee(@PathVariable Long id, @RequestBody Map<String, Object> fieldUpdate) {
        return ResponseEntity.ok(employeeService.updatePartialEmployee(id, fieldUpdate));
    }
}












