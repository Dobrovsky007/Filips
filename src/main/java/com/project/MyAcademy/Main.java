package com.project.MyAcademy;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.project.MyAcademy.service.StudentService;

public class Main {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(MyAcademyApplication.class, args);
        
        StudentService studentService = context.getBean(StudentService.class);
        
        try {
            var student = studentService.getStudentById(1);
            System.out.println("Student found: " + student.getFirstName() + " " + student.getLastName());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        
        SpringApplication.exit(context);
    }
}
