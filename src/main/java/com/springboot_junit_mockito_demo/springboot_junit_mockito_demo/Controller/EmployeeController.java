package com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Controller;


import org.springframework.web.bind.annotation.*;

import com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Model.Employee;
import com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Service.EmployeeService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee emp) {
        return service.addEmployee(emp);
    }

    @GetMapping("/{id}")
    public Optional<Employee> getEmployee(@PathVariable int id) {
        return service.getEmployee(id);
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }
}