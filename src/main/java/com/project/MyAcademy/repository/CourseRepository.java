package com.project.MyAcademy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.MyAcademy.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Integer> {
    
}
