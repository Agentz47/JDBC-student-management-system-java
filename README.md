# Student Management System (JDBC)

A console-based Student Management System developed using Java, JDBC, and MySQL. This project demonstrates CRUD operations, Object-Oriented Programming (OOP), database connectivity, exception handling, input validation, and the DAO (Data Access Object) design pattern.

## Features

### Student Management

* Add Student
* View All Students
* Search Student by ID
* Update Student Details
* Delete Student

### Validation

* Duplicate Student ID Prevention
* Empty Name Validation
* Empty Course Validation
* Age Validation
* InputMismatchException Handling

### Database Operations

* Insert Student Records
* Retrieve Student Records
* Update Student Records
* Delete Student Records

## Technologies Used

* Java
* JDBC
* MySQL
* XAMPP
* IntelliJ IDEA
* Git
* GitHub

## Project Structure

```text
src
│
├── database
│   └── DBConnection.java
│
├── dao
│   └── StudentDAO.java
│
├── model
│   └── Student.java
│
└── Main.java
```

## Database Schema

Database:

```sql
student_management
```

Table:

```sql
CREATE TABLE students (
    id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    course VARCHAR(100) NOT NULL
);
```

## OOP Concepts Implemented

### Encapsulation

Private fields with getters and setters.

### Abstraction

DAO layer hides database implementation details from Main.java.

### Separation of Concerns

* Model Layer → Student
* DAO Layer → Database Operations
* Main Layer → User Interaction

## CRUD Operations

### Add Student

Uses:

```sql
INSERT INTO students
```

### View Students

Uses:

```sql
SELECT * FROM students
```

### Search Student

Uses:

```sql
SELECT * FROM students WHERE id = ?
```

### Update Student

Uses:

```sql
UPDATE students
SET name = ?, age = ?, course = ?
WHERE id = ?
```

### Delete Student

Uses:

```sql
DELETE FROM students
WHERE id = ?
```

## Learning Outcomes

This project helped reinforce:

* JDBC Connectivity
* PreparedStatement
* ResultSet
* CRUD Operations
* MySQL Integration
* DAO Pattern
* Exception Handling
* Input Validation
* Console Application Development

## Future Improvements

* Student Sorting
* Search by Name
* Course Management
* Login System
* File Export
* Maven Integration
* Spring Boot REST API
* JPA / Hibernate

## Main Menu

![Main Menu](screenshots/main-menu.png)

## Add Student

![Add Student](screenshots/add-student.png)

## View Students

![View Students](screenshots/view-students.png)

## Search Student

![Search Student](screenshots/search-student.png)

## Update Student

![Update Student](screenshots/update-student.png)

## Delete Student

![Delete Student](screenshots/delete-student.png)

## Database Table

![Database Table](screenshots/database-table.png)

## Author

Sajidh Yazeen

BSc (Hons) Software Engineering
