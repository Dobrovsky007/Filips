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
    
    public Student addStudent(Student student){
        if(student.getEmail() == null || student.getEmail().trim().isEmpty()){
            throw new IllegalArgumentException("Student email cannot be empty");
        }
        return studentRepository.save(student);
    }
    
    public Student updateStudent(int id, Student updatedStudent){
        return studentRepository.findById(id)
                .map(existingStudent -> {
                    existingStudent.setFirstName(updatedStudent.getFirstName());
                    existingStudent.setLastName(updatedStudent.getLastName());
                    existingStudent.setEmail(updatedStudent.getEmail());
                    return studentRepository.save(existingStudent);
                })
                .orElseThrow(() -> new IllegalArgumentException("NO student with this id found"));
    }
    
    public void deleteStudent(int id){
        if(!studentRepository.existsById(id)){
            throw new IllegalArgumentException("NO student with this id found");
        }
        studentRepository.deleteById(id);
    }
}
