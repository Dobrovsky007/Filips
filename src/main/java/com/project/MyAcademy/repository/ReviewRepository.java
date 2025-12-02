package com.project.MyAcademy.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.MyAcademy.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer> {
    
}
