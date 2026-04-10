package com.example.studentmanagement.repository;

import com.example.studentmanagement.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository interface for Student entity.
 */
public interface StudentRepository extends JpaRepository<Student, Long> {

    // TODO: Implement method to find student by email
    Optional<Student> findByEmail(String email);

    // TODO: Implement method to check if email exists
    boolean existsByEmail(String email);
}