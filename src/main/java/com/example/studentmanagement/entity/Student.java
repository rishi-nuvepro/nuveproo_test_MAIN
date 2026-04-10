package com.example.studentmanagement.entity;

import javax.persistence.*;
import javax.validation.constraints.*;

/**
 * Entity representing a Student.
 */
@Entity
@Table(name = "students", uniqueConstraints = {
        @UniqueConstraint(columnNames = "email")
})
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is mandatory")
    private String name;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email must be valid")
    private String email;

    @NotNull(message = "Age is mandatory")
    @Min(value = 5, message = "Age must be between 5 and 100")
    @Max(value = 100, message = "Age must be between 5 and 100")
    private Integer age;

    public Student() {
        // TODO: Implement default constructor if needed
    }

    public Student(String name, String email, Integer age) {
        // TODO: Implement constructor logic
    }

    public Student(Long id, String name, String email, Integer age) {
        // TODO: Implement constructor logic
    }

    public Long getId() {
        // TODO: Return student id
        return null;
    }

    public String getName() {
        // TODO: Return student name
        return null;
    }

    public void setName(String name) {
        // TODO: Set student name
    }

    public String getEmail() {
        // TODO: Return student email
        return null;
    }

    public void setEmail(String email) {
        // TODO: Set student email
    }

    public Integer getAge() {
        // TODO: Return student age
        return null;
    }

    public void setAge(Integer age) {
        // TODO: Set student age
    }
}