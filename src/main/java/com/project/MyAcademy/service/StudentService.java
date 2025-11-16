package com.project.MyAcademy.service;

import org.springframework.stereotype.Service;

import com.project.MyAcademy.entity.Student;
import com.project.MyAcademy.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    
    public Student getStudentById(int id){
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO student with this id found"));
    }
}
