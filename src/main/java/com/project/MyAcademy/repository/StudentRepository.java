package com.project.MyAcademy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.MyAcademy.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    
}
