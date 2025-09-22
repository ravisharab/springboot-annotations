package com.springboot.annotations.springboot.annotations.demoi.model;

import org.springframework.stereotype.Component;

@Component
public class Employee {
    public Employee() {
        System.out.println("Employee Object Created "+this.hashCode());
    }
}
