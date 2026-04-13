package com.example.api.service;


import com.example.api.entity.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


public class EmployeeServiceTest {

    private EmployeeService employeeService;

    @BeforeEach
    void setUp()
    {
        employeeService = new EmployeeService();
        employeeService.init(); // manually call @PostConstruct
    }

    @Test
    void getAllEmployees_shouldReturn100Records()
    {
        List<Employee> employees = employeeService.getAll();
        assertNotNull(employees);
        assertEquals(100, employees.size());
    }
}
