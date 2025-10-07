package com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Repository;


import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.springboot_junit_mockito_demo.springboot_junit_mockito_demo.Model.Employee;




@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}

