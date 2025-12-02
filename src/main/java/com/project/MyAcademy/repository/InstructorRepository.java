package com.project.MyAcademy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.MyAcademy.entity.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor, Integer> {
    
}
