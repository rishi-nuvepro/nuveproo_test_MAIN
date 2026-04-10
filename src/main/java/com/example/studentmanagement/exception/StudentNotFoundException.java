package com.example.studentmanagement.exception;

/**
 * Exception thrown when a student is not found.
 */
public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(Long id) {
        // TODO: Call superclass with appropriate message
        super("Student not found");
    }
}