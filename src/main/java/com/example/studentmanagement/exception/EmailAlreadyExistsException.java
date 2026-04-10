package com.example.studentmanagement.exception;

/**
 * Exception thrown when a student email already exists.
 */
public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException() {
        // TODO: Call superclass with appropriate message
        super("Email already exists");
    }
}