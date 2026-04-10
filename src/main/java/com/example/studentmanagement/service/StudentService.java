package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.Student;
import com.example.studentmanagement.exception.EmailAlreadyExistsException;
import com.example.studentmanagement.exception.StudentNotFoundException;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service class for Student business logic.
 */
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Transactional
    public Student createStudent(Student student) {
        // TODO: Implement logic to create a new student
        return null;
    }

    public List<Student> getAllStudents() {
        // TODO: Implement logic to get all students
        return null;
    }

    public Student getStudentById(Long id) {
        // TODO: Implement logic to get a student by id
        return null;
    }

    @Transactional
    public Student updateStudent(Long id, Student updatedStudent) {
        // TODO: Implement logic to update a student
        return null;
    }

    @Transactional
    public void deleteStudent(Long id) {
        // TODO: Implement logic to delete a student
    }
}