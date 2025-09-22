package com.springboot.annotations.springboot.annotations.demoi.controller;

import com.springboot.annotations.springboot.annotations.demoi.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
    public EmployeeController() {
        System.out.println("Employee Controller Object Created "+this.hashCode());
    }
    @Autowired
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    public void setEmployeeService(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
}
