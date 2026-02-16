package com.project.MyAcademy.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.project.MyAcademy.dto.StudentBasicDTO;
import com.project.MyAcademy.dto.StudentDetailDTO;
import com.project.MyAcademy.dto.StudentPublicDto;
import com.project.MyAcademy.entity.Course;
import com.project.MyAcademy.entity.Student;
import com.project.MyAcademy.exception.ResourceNotFoundException;
import com.project.MyAcademy.repository.StudentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    
    // Retrieve all students using repository
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    // Retrieve student by ID using repository
    public Student getStudentById(int id){
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO student with this id found"));
    }
    
    // Retrieve all students as basic DTOs
    public List<StudentBasicDTO> getAllStudentsBasic() {
        return studentRepository.findAll().stream()
                .map(this::convertToBasicDTO)
                .collect(Collectors.toList());
    }
    
    // Retrieve student by ID as basic DTO
    public StudentBasicDTO getStudentBasicById(int id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO student with this id found"));
        return convertToBasicDTO(student);
    }
    
    // Retrieve all students as detail DTOs
    public List<StudentDetailDTO> getAllStudentsDetail() {
        return studentRepository.findAll().stream()
                .map(this::convertToDetailDTO)
                .collect(Collectors.toList());
    }
    
    // Retrieve student by ID as detail DTO
    public StudentDetailDTO getStudentDetailById(int id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("NO student with this id found"));
        return convertToDetailDTO(student);
    }
    
    // Retrieve student by ID as public DTO
    public StudentPublicDto getStudentPublicById(int id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
        return convertToPublicDto(student);
    }
    
    // Check if student exists using repository
    public boolean studentExists(int id) {
        return studentRepository.existsById(id);
    }
    
    // Count total students using repository
    public long countStudents() {
        return studentRepository.count();
    }
    
    // Helper method to convert Student entity to StudentBasicDTO
    private StudentBasicDTO convertToBasicDTO(Student student) {
        String fullName = student.getFirstName() + " " + student.getLastName();
        String surnameInitials = student.getLastName() != null && !student.getLastName().isEmpty() 
                ? student.getLastName().substring(0, 1).toUpperCase() + "." 
                : "";
        int coursesCount = student.getCourses() != null ? student.getCourses().size() : 0;
        
        return new StudentBasicDTO(
                student.getId(),
                fullName,
                surnameInitials,
                coursesCount
        );
    }
    
    // Helper method to convert Student entity to StudentDetailDTO
    private StudentDetailDTO convertToDetailDTO(Student student) {
        String fullName = student.getFirstName() + " " + student.getLastName();
        List<String> courseNames = student.getCourses() != null 
                ? student.getCourses().stream()
                        .map(Course::getTitle)
                        .collect(Collectors.toList())
                : List.of();
        
        return new StudentDetailDTO(
                student.getId(),
                fullName,
                student.getLastName(),
                courseNames
        );
    }
    
    // Helper method to convert Student entity to StudentPublicDto
    private StudentPublicDto convertToPublicDto(Student student) {
        int coursesCount = student.getCourses() != null ? student.getCourses().size() : 0;
        
        return new StudentPublicDto(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                coursesCount
        );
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
