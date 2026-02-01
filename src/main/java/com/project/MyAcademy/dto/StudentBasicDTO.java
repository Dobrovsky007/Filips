package com.project.MyAcademy.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentBasicDTO {
    
    private int id;
    private String name;
    private String surnameInitials;
    private int enrolledCoursesCount;
}
