package com.springboot.annotations.springboot.annotations.demoi.config;

import com.springboot.annotations.springboot.annotations.demoi.model.Employee;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration
public class AnnotationConfiguration {

    @Bean
    public Employee getEmployeeObject(){
        return new Employee();
    }
}
