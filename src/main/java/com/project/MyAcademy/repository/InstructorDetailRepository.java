package com.project.MyAcademy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.MyAcademy.entity.InstructorDetail;

public interface InstructorDetailRepository extends JpaRepository<InstructorDetail, Integer> {
    
}
