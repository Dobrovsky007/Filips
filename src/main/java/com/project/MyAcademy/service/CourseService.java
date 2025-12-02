package com.project.MyAcademy.service;

import org.springframework.stereotype.Service;

import com.project.MyAcademy.entity.Course;
import com.project.MyAcademy.repository.CourseRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    
    public Course getCourseById(int id){
        return courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO course with this id found"));
    }
    
    public Course addCourse(Course course){
        if(course.getTitle() == null || course.getTitle().trim().isEmpty()){
            throw new IllegalArgumentException("Course title cannot be empty");
        }
        return courseRepository.save(course);
    }
    
    public Course updateCourse(int id, Course updatedCourse){
        return courseRepository.findById(id)
                .map(existingCourse -> {
                    existingCourse.setTitle(updatedCourse.getTitle());
                    existingCourse.setInstructor(updatedCourse.getInstructor());
                    return courseRepository.save(existingCourse);
                })
                .orElseThrow(() -> new IllegalArgumentException("NO course with this id found"));
    }
    
    public void deleteCourse(int id){
        if(!courseRepository.existsById(id)){
            throw new IllegalArgumentException("NO course with this id found");
        }
        courseRepository.deleteById(id);
    }
}
