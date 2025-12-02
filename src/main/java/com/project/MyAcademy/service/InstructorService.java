package com.project.MyAcademy.service;

import org.springframework.stereotype.Service;

import com.project.MyAcademy.entity.Instructor;
import com.project.MyAcademy.repository.InstructorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InstructorService {

    private final InstructorRepository instructorRepository;
    
    public Instructor getInstructorById(int id){
        return instructorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO instructor with this id found"));
    }
    
    public Instructor addInstructor(Instructor instructor){
        if(instructor.getEmail() == null || instructor.getEmail().trim().isEmpty()){
            throw new IllegalArgumentException("Instructor email cannot be empty");
        }
        return instructorRepository.save(instructor);
    }
    
    public Instructor updateInstructor(int id, Instructor updatedInstructor){
        return instructorRepository.findById(id)
                .map(existingInstructor -> {
                    existingInstructor.setFirstName(updatedInstructor.getFirstName());
                    existingInstructor.setLastName(updatedInstructor.getLastName());
                    existingInstructor.setEmail(updatedInstructor.getEmail());
                    existingInstructor.setInstructorDetail(updatedInstructor.getInstructorDetail());
                    return instructorRepository.save(existingInstructor);
                })
                .orElseThrow(() -> new IllegalArgumentException("NO instructor with this id found"));
    }
    
    public void deleteInstructor(int id){
        if(!instructorRepository.existsById(id)){
            throw new IllegalArgumentException("NO instructor with this id found");
        }
        instructorRepository.deleteById(id);
    }
}
