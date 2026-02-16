package com.project.MyAcademy.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.MyAcademy.dto.StudentPublicDto;
import com.project.MyAcademy.service.StudentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/kastella")
@RequiredArgsConstructor
public class KastellaController {
    
    private final StudentService studentService;
    
    @GetMapping("/test")
    public ResponseEntity<Map<String, String>> test() {
        Map<String, String> response = new HashMap<>();
        response.put("date", "09-02-2026");
        response.put("author", "Filip Kastella");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/student/{id}")
    public ResponseEntity<StudentPublicDto> getStudent(@PathVariable int id) {
        StudentPublicDto student = studentService.getStudentPublicById(id);
        return ResponseEntity.ok(student);
    }
}
