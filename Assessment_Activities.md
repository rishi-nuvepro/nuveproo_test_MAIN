# Title: Student Management Application - Spring Boot REST API Assessment

## Assessment Overview
In this assessment, you will develop a simple Student Management Application using Java and the Spring Boot framework. The application will expose RESTful API endpoints to perform basic CRUD (Create, Read, Update, Delete) operations on student records. You will implement entity modeling, validation, persistence using a relational database, and basic error handling.

The assessment is designed to help you practice core Java concepts, Spring Boot REST API development, database integration using JPA/Hibernate, and writing simple validation logic. You will also gain experience with JUnit for basic testing and learn how to structure a beginner-level backend application.

## Difficulty Level
Beginner

## Duration
90 minutes

## Type
Assessment Project

## What you will learn
By the end of this, you will be able to:
- Design and implement a RESTful API using Spring Boot.
- Model entities and map them to a relational database using JPA.
- Apply basic validation rules to API input data.
- Perform CRUD operations and handle error scenarios.
- Write and execute simple JUnit tests for API endpoints.

## What you will be provided
- Boilerplate code to develop the complete system.
- The boilerplate code is available in the lab Desktop > Project
- Instructions to guide you through the assessment tasks.
- A development environment pre-configured for you to start coding immediately.

## What you need to know
- Basic Java programming concepts (classes, objects, methods)
- Fundamentals of Spring Boot and REST APIs
- Basic SQL and relational database concepts
- How to use JUnit for unit testing

## Skill Tags
Java, Spring Boot, REST API, JPA, SQL, JUnit, Validation, CRUD

## What you will do
You will build a Student Management Application that allows users to create, view, update, and delete student records via RESTful API endpoints. The application will use Spring Boot for the backend, JPA/Hibernate for database persistence, and will enforce basic validation rules on student data.

Your primary tasks will involve:
- Implementing the Student entity with appropriate fields and validation constraints.
- Creating REST API endpoints for CRUD operations on students.
- Integrating the application with a relational database using Spring Data JPA.
- Handling error cases such as invalid input and not found scenarios.

Your overall goal is to ensure the application meets the functional requirements, passes all validation and persistence checks, and exposes a clean, beginner-friendly REST API.

## Objectives

### Important to Note
- You are provided with a Project folder in the Lab Desktop.
- Project folder contains the application.
- You are provided with a boilerplate code within the project.
- The boilerplate code has necessary instructions in addition to what is given under the activities to develop the complete system. Please follow the instructions.
- Do not modify the Default Code blocks given in the boilerplate code.
- Open the Project folder in your IDE to develop the code.

### Implement API Endpoints

#### StudentController:

**Create Student (/api/students): POST**
- Access: All users
- Action: Creates a new student record with the provided details.

**Get All Students (/api/students): GET**
- Access: All users
- Action: Retrieves a list of all students.

**Get Student By ID (/api/students/{id}): GET**
- Access: All users
- Action: Retrieves a student by their unique ID.

**Update Student (/api/students/{id}): PUT**
- Access: All users
- Action: Updates the details of an existing student.

**Delete Student (/api/students/{id}): DELETE**
- Access: All users
- Action: Deletes a student by their unique ID.

## Entity

### Student
**Fields:** id (Auto-generated), name, email, age

**Constraints:**
- id: Auto-generated primary key.
- name: Mandatory, must not be blank.
- email: Mandatory, must be a valid email format, must be unique.
- age: Mandatory, must be an integer between 5 and 100 (inclusive).

## Database & Persistence

### StudentDB
- Database Type: H2 (In-Memory)
- Database Name: studentdb
- Table Name: students

## Project Build Status
Ensure successful project build by executing the following command in the project directory:
```
mvn clean install
```
or, if using Gradle:
```
./gradlew build
```

## Test the API Endpoints

### Use Postman:

**1. Create Student**
Valid Request Body:
```json
{
    "name": "Alice Johnson",
    "email": "alice.johnson@example.com",
    "age": 20
}
```
Valid Response (201 Created):
```json
{
    "id": 1,
    "name": "Alice Johnson",
    "email": "alice.johnson@example.com",
    "age": 20
}
```

Invalid Request Body (missing name):
```json
{
    "email": "bob@example.com",
    "age": 19
}
```
Invalid Response (400 Bad Request):
```json
{
    "timestamp": 1758158011963,
    "status": 400,
    "errors": [
        "Name is mandatory"
    ]
}
```

Invalid Request Body (invalid email):
```json
{
    "name": "Bob",
    "email": "bob-at-example.com",
    "age": 19
}
```
Invalid Response (400 Bad Request):
```json
{
    "timestamp": 1758158011963,
    "status": 400,
    "errors": [
        "Email must be valid"
    ]
}
```

Invalid Request Body (age below minimum):
```json
{
    "name": "Charlie",
    "email": "charlie@example.com",
    "age": 3
}
```
Invalid Response (400 Bad Request):
```json
{
    "timestamp": 1758158011963,
    "status": 400,
    "errors": [
        "Age must be between 5 and 100"
    ]
}
```

Invalid Request Body (duplicate email):
```json
{
    "name": "Eve",
    "email": "alice.johnson@example.com",
    "age": 22
}
```
Invalid Response (400 Bad Request):
```json
{
    "timestamp": 1758158011963,
    "status": 400,
    "errors": [
        "Email already exists"
    ]
}
```

**2. Get All Students**
Request:
```
GET /api/students
```
Valid Response (200 OK):
```json
[
    {
        "id": 1,
        "name": "Alice Johnson",
        "email": "alice.johnson@example.com",
        "age": 20
    },
    {
        "id": 2,
        "name": "Bob Smith",
        "email": "bob.smith@example.com",
        "age": 19
    }
]
```
Valid Response (200 OK, empty list):
```json
[]
```

**3. Get Student By ID**
Request:
```
GET /api/students/1
```
Valid Response (200 OK):
```json
{
    "id": 1,
    "name": "Alice Johnson",
    "email": "alice.johnson@example.com",
    "age": 20
}
```
Invalid Request (non-existent ID):
```
GET /api/students/999
```
Invalid Response (404 Not Found):
```json
{
    "timestamp": 1758158011963,
    "status": 404,
    "error": "Student not found"
}
```

**4. Update Student**
Valid Request Body:
```json
{
    "name": "Alice Smith",
    "email": "alice.smith@example.com",
    "age": 21
}
```
Valid Response (200 OK):
```json
{
    "id": 1,
    "name": "Alice Smith",
    "email": "alice.smith@example.com",
    "age": 21
}
```

Invalid Request Body (invalid email):
```json
{
    "name": "David",
    "email": "david-at-example.com",
    "age": 18
}
```
Invalid Response (400 Bad Request):
```json
{
    "timestamp": 1758158011963,
    "status": 400,
    "errors": [
        "Email must be valid"
    ]
}
```

Invalid Request Body (missing name):
```json
{
    "email": "david@example.com",
    "age": 18
}
```
Invalid Response (400 Bad Request):
```json
{
    "timestamp": 1758158011963,
    "status": 400,
    "errors": [
        "Name is mandatory"
    ]
}
```

Invalid Request (non-existent ID):
```
PUT /api/students/999
```
Request Body:
```json
{
    "name": "Non Existent",
    "email": "nonexistent@example.com",
    "age": 22
}
```
Invalid Response (404 Not Found):
```json
{
    "timestamp": 1758158011963,
    "status": 404,
    "error": "Student not found"
}
```

**5. Delete Student**
Request:
```
DELETE /api/students/1
```
Valid Response (204 No Content):
```
(no body)
```

Invalid Request (non-existent ID):
```
DELETE /api/students/999
```
Invalid Response (404 Not Found):
```json
{
    "timestamp": 1758158011963,
    "status": 404,
    "error": "Student not found"
}
```

## Testcases

| Test Case | Marks |
|-----------|-------|
| Student: Validate Persistence & Validation Annotations | 6 |
| StudentController: Successfully create a valid record (201 Created) | 8 |
| StudentController: Retrieve list of all records (200 OK) | 6 |
| StudentController: Get record by ID (200 OK) | 6 |
| StudentController: Update an existing record (200 OK) | 8 |
| StudentController: Delete a record (204 No Content) | 6 |
| StudentController: Reject creation with invalid/missing data (400 Bad Request) | 6 |
| StudentController: Handle not found scenario (404 Not Found) | 6 |
| Database: Verify data persistence | 6 |