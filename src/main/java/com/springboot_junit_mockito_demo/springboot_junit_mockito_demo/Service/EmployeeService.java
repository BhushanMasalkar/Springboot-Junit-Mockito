package com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Service;


import org.springframework.stereotype.Service;

import com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Model.Employee;
import com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Repository.EmployeeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public Employee addEmployee(Employee emp) {
        return repo.save(emp);
    }

    public Optional<Employee> getEmployee(int id) {
        return repo.findById(id);
    }

    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }
}