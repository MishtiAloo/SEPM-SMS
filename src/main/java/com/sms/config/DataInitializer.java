package com.sms.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.sms.model.Department;
import com.sms.repository.DepartmentRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public void run(String... args) {
        if (departmentRepository.count() == 0) {
            departmentRepository.save(new Department("Computer Science"));
            departmentRepository.save(new Department("Mathematics"));
            departmentRepository.save(new Department("Physics"));
            departmentRepository.save(new Department("English"));
            departmentRepository.save(new Department("Chemistry"));
        }
    }
}
