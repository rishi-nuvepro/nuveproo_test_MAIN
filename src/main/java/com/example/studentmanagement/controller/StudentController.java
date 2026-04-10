package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

/**
 * REST controller for Student endpoints.
 */
@RestController
@RequestMapping("/api/students")
@Validated
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    /**
     * Create Student endpoint.
     */
    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        // TODO: Implement create student endpoint
        return null;
    }

    /**
     * Get All Students endpoint.
     */
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        // TODO: Implement get all students endpoint
        return null;
    }

    /**
     * Get Student By ID endpoint.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        // TODO: Implement get student by id endpoint
        return null;
    }

    /**
     * Update Student endpoint.
     */
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id, @Valid @RequestBody Student student) {
        // TODO: Implement update student endpoint
        return null;
    }

    /**
     * Delete Student endpoint.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        // TODO: Implement delete student endpoint
        return null;
    }
}