package com.example.api.service;

import com.example.api.entity.Employee;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmployeeService {

    private final List<Employee> employeeList = new ArrayList<>();

    @PostConstruct
    public void init(){
        System.out.println("Creating employees at startup...");

        for(long i=1;i<= 100;i++){
            employeeList.add(new Employee(i,"Employee - "+i,
                    "Dept - "+( i%5), (double) (3000+i*100)));
        }
    }

    public List<Employee> getAll(){
        return employeeList;
    }
}
