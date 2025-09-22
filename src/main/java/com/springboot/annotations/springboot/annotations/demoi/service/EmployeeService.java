package com.springboot.annotations.springboot.annotations.demoi.service;

import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    public EmployeeService() {
        System.out.println("Employee Service Object Created "+this.hashCode());
    }
}
