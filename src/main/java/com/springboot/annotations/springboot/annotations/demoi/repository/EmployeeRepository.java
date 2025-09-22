package com.springboot.annotations.springboot.annotations.demoi.repository;

import org.springframework.stereotype.Repository;

@Repository
public class EmployeeRepository{
    public EmployeeRepository() {
        System.out.println("Employee Repository Object Created "+this.hashCode());
    }

}
