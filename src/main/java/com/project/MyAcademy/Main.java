package com.project.MyAcademy;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.project.MyAcademy.entity.*;
import com.project.MyAcademy.service.*;

public class Main {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(MyAcademyApplication.class, args);
        
        // Get all services
        StudentService studentService = context.getBean(StudentService.class);
        InstructorService instructorService = context.getBean(InstructorService.class);
        InstructorDetailService instructorDetailService = context.getBean(InstructorDetailService.class);
        CourseService courseService = context.getBean(CourseService.class);
        ReviewService reviewService = context.getBean(ReviewService.class);
        
        System.out.println("\n========== TESTING STUDENT SERVICE ==========");
        testStudentOperations(studentService);
        
        System.out.println("\n========== TESTING INSTRUCTOR SERVICE ==========");
        testInstructorOperations(instructorService, instructorDetailService);
        
        System.out.println("\n========== TESTING COURSE SERVICE ==========");
        testCourseOperations(courseService, instructorService);
        
        System.out.println("\n========== TESTING REVIEW SERVICE ==========");
        testReviewOperations(reviewService, courseService);
        
        System.out.println("\n========== TESTING RELATIONSHIPS ==========");
        testRelationships(studentService, courseService, instructorService);
        
        SpringApplication.exit(context);
    }
    
    private static void testStudentOperations(StudentService studentService) {
        try {
            // Get student by ID
            var student = studentService.getStudentById(1);
            System.out.println("✓ Student found: " + student.getFirstName() + " " + student.getLastName());
            
            // Add new student
            Student newStudent = new Student();
            newStudent.setFirstName("Jane");
            newStudent.setLastName("Doe");
            newStudent.setEmail("jane.doe@example.com");
            var savedStudent = studentService.addStudent(newStudent);
            System.out.println("✓ New student added: " + savedStudent.getFirstName() + " " + savedStudent.getLastName());
            
            // Update student
            savedStudent.setEmail("jane.updated@example.com");
            var updatedStudent = studentService.updateStudent(savedStudent.getId(), savedStudent);
            System.out.println("✓ Student updated: " + updatedStudent.getEmail());
            
            // Delete student
            studentService.deleteStudent(savedStudent.getId());
            System.out.println("✓ Student deleted successfully");
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    private static void testInstructorOperations(InstructorService instructorService, 
                                                   InstructorDetailService instructorDetailService) {
        try {
            // Get instructor by ID
            var instructor = instructorService.getInstructorById(1);
            System.out.println("✓ Instructor found: " + instructor.getFirstName() + " " + instructor.getLastName());
            
            // Get instructor detail
            if (instructor.getInstructorDetail() != null) {
                var detail = instructorDetailService.getInstructorDetailById(instructor.getInstructorDetail().getId());
                System.out.println("✓ Instructor detail: " + detail.getYoutubeChannel() + ", Hobby: " + detail.getHobby());
            }
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    private static void testCourseOperations(CourseService courseService, InstructorService instructorService) {
        try {
            // Get course by ID
            var course = courseService.getCourseById(1);
            System.out.println("✓ Course found: " + course.getTitle());
            
            if (course.getInstructor() != null) {
                System.out.println("  Taught by: " + course.getInstructor().getFirstName() + " " + 
                                   course.getInstructor().getLastName());
            }
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    private static void testReviewOperations(ReviewService reviewService, CourseService courseService) {
        try {
            // Get review by ID
            var review = reviewService.getReviewById(1);
            System.out.println("✓ Review found: " + review.getComment());
            
            if (review.getCourse() != null) {
                System.out.println("  For course: " + review.getCourse().getTitle());
            }
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
    
    private static void testRelationships(StudentService studentService, CourseService courseService, 
                                           InstructorService instructorService) {
        try {
            // Test Many-to-Many: Student-Course
            var student = studentService.getStudentById(1);
            if (student.getCourses() != null && !student.getCourses().isEmpty()) {
                System.out.println("✓ Student " + student.getFirstName() + " is enrolled in " + 
                                   student.getCourses().size() + " course(s)");
                for (Course course : student.getCourses()) {
                    System.out.println("  - " + course.getTitle());
                }
            }
            
            // Test One-to-Many: Instructor-Courses
            var instructor = instructorService.getInstructorById(1);
            if (instructor.getCourses() != null && !instructor.getCourses().isEmpty()) {
                System.out.println("✓ Instructor " + instructor.getFirstName() + " teaches " + 
                                   instructor.getCourses().size() + " course(s)");
                for (Course course : instructor.getCourses()) {
                    System.out.println("  - " + course.getTitle());
                }
            }
            
            // Test One-to-Many: Course-Reviews
            var course = courseService.getCourseById(1);
            if (course.getReviews() != null && !course.getReviews().isEmpty()) {
                System.out.println("✓ Course '" + course.getTitle() + "' has " + 
                                   course.getReviews().size() + " review(s)");
                for (Review review : course.getReviews()) {
                    System.out.println("  - " + review.getComment());
                }
            }
            
        } catch (Exception e) {
            System.out.println("✗ Error: " + e.getMessage());
        }
    }
}
