package com.project.MyAcademy.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDetailDTO {
    
    private int id;
    private String name;
    private String fullSurname;
    private List<String> courseNames;
}
