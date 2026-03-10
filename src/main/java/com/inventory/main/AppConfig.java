package com.inventory.main;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.inventory.model.Student;

@Configuration
@ComponentScan(basePackages = "com.inventory")
public class AppConfig {

    @Bean
    public Student student() {
        Student s = new Student();
        s.setStudentId(101);
        s.setName("Bhavya");
        s.setCourse("Java");
        s.setYear(3);
        return s;
    }
}