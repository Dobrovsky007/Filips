package com.project.MyAcademy.service;

import org.springframework.stereotype.Service;

import com.project.MyAcademy.entity.Review;
import com.project.MyAcademy.repository.ReviewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    
    public Review getReviewById(int id){
        return reviewRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO review with this id found"));
    }
    
    public Review addReview(Review review){
        if(review.getComment() == null || review.getComment().trim().isEmpty()){
            throw new IllegalArgumentException("Review comment cannot be empty");
        }
        return reviewRepository.save(review);
    }
    
    public Review updateReview(int id, Review updatedReview){
        return reviewRepository.findById(id)
                .map(existingReview -> {
                    existingReview.setComment(updatedReview.getComment());
                    existingReview.setCourse(updatedReview.getCourse());
                    return reviewRepository.save(existingReview);
                })
                .orElseThrow(() -> new IllegalArgumentException("NO review with this id found"));
    }
    
    public void deleteReview(int id){
        if(!reviewRepository.existsById(id)){
            throw new IllegalArgumentException("NO review with this id found");
        }
        reviewRepository.deleteById(id);
    }
}
