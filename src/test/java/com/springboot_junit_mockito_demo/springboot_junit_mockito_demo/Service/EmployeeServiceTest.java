package com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Service;

import com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Model.Employee;
import com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddEmployee() {
        Employee emp = new Employee(1, "John Doe", "IT");
        when(employeeRepository.save(emp)).thenReturn(emp);

        Employee result = employeeService.addEmployee(emp);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        assertEquals("IT", result.getDepartment());
        verify(employeeRepository, times(1)).save(emp);
    }

    @Test
    void testGetEmployee_WhenExists() {
        Employee emp = new Employee(1, "Jane Smith", "HR");
        when(employeeRepository.findById(1)).thenReturn(Optional.of(emp));

        Optional<Employee> result = employeeService.getEmployee(1);

        assertTrue(result.isPresent());
        assertEquals("Jane Smith", result.get().getName());
        verify(employeeRepository, times(1)).findById(1);
    }

    @Test
    void testGetEmployee_WhenNotExists() {
        when(employeeRepository.findById(99)).thenReturn(Optional.empty());

        Optional<Employee> result = employeeService.getEmployee(99);

        assertFalse(result.isPresent());
        verify(employeeRepository, times(1)).findById(99);
    }

    @Test
    void testGetAllEmployees() {
        Employee emp1 = new Employee(1, "John Doe", "IT");
        Employee emp2 = new Employee(2, "Jane Smith", "HR");
        List<Employee> employees = Arrays.asList(emp1, emp2);

        when(employeeRepository.findAll()).thenReturn(employees);

        List<Employee> result = employeeService.getAllEmployees();

        assertEquals(2, result.size());
        verify(employeeRepository, times(1)).findAll();
    }
}
