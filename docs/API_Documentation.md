# API Documentation

## Student Course Management System - API Reference

This document describes the main classes and methods in the Student Course Management System.

---

## Core Services

### StudentService

Handles all student-related operations.

```java
public class StudentService {
    /**
     * Add a new student to the system
     * Validates all input fields before adding
     * @throws InvalidInputException if validation fails
     */
    public void addStudent() throws InvalidInputException
    
    /**
     * Display student management menu
     */
    public void displayStudentManagementMenu()
    
    /**
     * Display interactive menu for student operations
     * @param option Menu option selected
     */
    public void displayMenu(int option)
}
```

**Usage Example:**
```java
StudentService studentService = new StudentService();
studentService.displayMenu(1);  // Open student management menu
```

---

### CourseService

Manages course operations.

```java
public class CourseService {
    /**
     * Add a new course with auto-generated ID
     * @throws InvalidInputException if course details are invalid
     */
    public void addNewCourse() throws InvalidInputException
    
    /**
     * Display course management menu
     */
    public void displayCourseMenu()
}
```

**Usage Example:**
```java
CourseService courseService = new CourseService();
courseService.displayCourseMenu();
```

---

### EnrollmentService

Handles student enrollments in courses.

```java
public class EnrollmentService {
    /**
     * Create new enrollment record
     * Validates student and course IDs
     * @throws InvalidInputException if validation fails
     */
    public void addEnrollment() throws InvalidInputException
    
    /**
     * Display enrollment management menu
     */
    public void displayEnrollmentMenu()
}
```

**Usage Example:**
```java
EnrollmentService enrollmentService = new EnrollmentService();
enrollmentService.displayEnrollmentMenu();
```

---

## Data Models

### Student

Represents a student in the system.

```java
public class Student extends Person {
    private String batch;           // Student batch/cohort
    private boolean isActive;       // Active status
    
    public Student(int id, String firstName, String lastName, 
                   String email, String batch, boolean isActive)
}
```

### Course

Represents a course.

```java
public class Course {
    public int id;
    public String courseName;
    public String description;
    public String durationInWeeks;
    public boolean active;
    
    public Course(int id, String courseName, String description, 
                  String durationInWeeks)
}
```

### Enrollment

Represents a student enrolled in a course.

```java
public class Enrollment {
    private int enrollmentId;
    private int studentId;
    private int courseId;
    private String enrollmentDate;
    private String status;
    
    public Enrollment(int enrollmentId, int studentId, int courseId, 
                      String enrollmentDate, String status)
}
```

---

## Repository Layer

### StudentRepository

Data access for students.

```java
public class StudentRepository {
    /**
     * Add student to repository
     * @param student Student object to add
     */
    public void addStudentRepository(Student student)
    
    /**
     * Retrieve all students
     */
    public void viewStudents()
    
    /**
     * Retrieve student by ID
     * @param id Student ID
     */
    public void viewStudentbyId(int id)
    
    /**
     * Deactivate a student
     * @param id Student ID
     */
    public void deactivateStudent(int id)
}
```

### CourseRepository

Data access for courses.

```java
public class CourseRepository {
    /**
     * Add course to repository
     * @param id Course ID
     * @param course Course object
     */
    public void courseAddRepository(int id, Course course)
    
    /**
     * View all courses
     */
    public void viewAllCourses()
    
    /**
     * View course by ID
     * @param id Course ID
     */
    public void viewCourseById(int id)
    
    /**
     * Deactivate course
     * @param id Course ID
     */
    public void deactivateCourse(int id)
}
```

### EnrollmentRepository

Data access for enrollments.

```java
public class EnrollmentRepository {
    /**
     * Add enrollment record
     * @param enrollment Enrollment object
     */
    public void addEnrollment(Enrollment enrollment)
    
    /**
     * View all enrollments
     */
    public void viewAllEnrollments()
    
    /**
     * View enrollment by ID
     * @param enrollmentId Enrollment ID
     */
    public void viewEnrollmentById(int enrollmentId)
    
    /**
     * View enrollments for specific student
     * @param studentId Student ID
     */
    public void viewEnrollmentsByStudentId(int studentId)
    
    /**
     * Update enrollment status
     * @param enrollmentId Enrollment ID
     * @param newStatus New status (e.g., "Active", "Completed")
     */
    public void updateEnrollmentStatus(int enrollmentId, String newStatus)
    
    /**
     * Delete enrollment
     * @param enrollmentId Enrollment ID
     */
    public void deleteEnrollment(int enrollmentId)
}
```

---

## Utility Classes

### IdGenerator

Auto-generates unique IDs starting from 100.

```java
public class IdGenerator {
    /**
     * Generate next sequential ID
     * @return Next ID (100, 101, 102, ...)
     */
    public static int generateId()
    
    /**
     * Reset ID counter to 100
     */
    public static void resetId()
    
    /**
     * Get current ID without incrementing
     * @return Current ID value
     */
    public static int getCurrentId()
}
```

**Usage Example:**
```java
int newId = IdGenerator.generateId();  // Returns 100, then 101, etc.
```

### InputValidator

Validates user input with various rules.

```java
public class InputValidator {
    /**
     * Validate non-empty string
     * @param input String to validate
     * @param fieldName Name of field for error message
     * @throws InvalidInputException if empty
     */
    public static void validateNotEmpty(String input, String fieldName)
    
    /**
     * Validate email format
     * @param email Email address to validate
     * @throws InvalidInputException if invalid format
     */
    public static void validateEmail(String email)
    
    /**
     * Validate string length
     * @param input String to check
     * @param fieldName Name of field
     * @param minLength Minimum length
     * @param maxLength Maximum length
     * @throws InvalidInputException if outside range
     */
    public static void validateLength(String input, String fieldName, 
                                       int minLength, int maxLength)
    
    /**
     * Validate positive integer
     * @param value Integer to validate
     * @param fieldName Name of field
     * @throws InvalidInputException if not positive
     */
    public static void validatePositive(int value, String fieldName)
    
    /**
     * Validate date format (YYYY-MM-DD)
     * @param date Date string to validate
     * @throws InvalidInputException if invalid format
     */
    public static void validateDateFormat(String date)
}
```

**Usage Example:**
```java
try {
    InputValidator.validateEmail("user@example.com");
    InputValidator.validateNotEmpty(name, "Student Name");
    InputValidator.validateLength(batch, "Batch", 1, 50);
} catch (InvalidInputException e) {
    System.out.println("Error: " + e.getMessage());
}
```

---

## Exception Handling

### InvalidInputException

Custom exception for validation errors.

```java
public class InvalidInputException extends Exception {
    /**
     * Create exception with message
     * @param message Error description
     */
    public InvalidInputException(String message)
    
    /**
     * Create exception with message and cause
     * @param message Error description
     * @param cause Root cause exception
     */
    public InvalidInputException(String message, Throwable cause)
}
```

**Usage Example:**
```java
try {
    addStudent();
} catch (InvalidInputException e) {
    System.out.println("Validation failed: " + e.getMessage());
}
```

---

## Menu Structure

### Main Menu (MenuOptions)

```
1. Student Management
2. Course Management
3. Enrollment Management
```

### Student Management Menu

```
1. Add Student
2. View Students
3. View Student by ID
4. Deactivate a Student
5. Exit
```

### Course Management Menu

```
1. Add Course
2. View All Courses
3. View Course by ID
4. Deactivate Course
5. Exit
```

### Enrollment Management Menu

```
1. Add Enrollment
2. View All Enrollments
3. View Enrollment by ID
4. View Enrollments by Student ID
5. Update Enrollment Status
6. Delete Enrollment
7. Exit
```

---

## Error Codes

| Code | Description | Solution |
|------|-------------|----------|
| 100 | Invalid email format | Enter valid email (e.g., user@example.com) |
| 101 | Field cannot be empty | Enter required information |
| 102 | String length invalid | Length must be within specified range |
| 103 | Invalid ID (not positive) | ID must be a positive number |
| 104 | Invalid date format | Use YYYY-MM-DD format |

---

## Performance Considerations

- **In-Memory Storage:** Uses HashMap (O(1) access)
- **ID Generation:** Sequential (no conflicts)
- **Validation:** Performed before database operations
- **Input Buffering:** Scanner usage with input validation

---

## Thread Safety

Current implementation is single-threaded. For multi-threaded use:
- Use `Collections.synchronizedMap()` instead of HashMap
- Add synchronization to service methods
- Use thread-safe IdGenerator

---

## Future Enhancements

- [ ] Database integration (SQL)
- [ ] REST API endpoints
- [ ] Web UI frontend
- [ ] User authentication
- [ ] Search and filtering
- [ ] Bulk import/export
- [ ] Transaction support

---

For questions or issues, please create an issue on the GitHub repository.
