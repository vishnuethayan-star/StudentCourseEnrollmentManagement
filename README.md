# Student Course Management System

A comprehensive Java application for managing students, courses, and enrollments. This system provides an interactive menu-driven interface to perform CRUD operations on student data, course information, and enrollment records.

## Features

### ✨ Core Functionality
- **Student Management**
  - Add new students with auto-generated IDs (starting from 100)
  - View all students
  - View student details by ID
  - Deactivate students
  - Input validation for all fields (email, name, batch)

- **Course Management**
  - Add new courses with auto-generated IDs
  - View all courses
  - View course details by ID
  - Deactivate courses

- **Enrollment Management**
  - Create student enrollments
  - View all enrollments
  - View enrollments by ID or Student ID
  - Update enrollment status
  - Delete enrollments

### 🛡️ Input Validation & Error Handling
- **InvalidInputException** - Custom exception for validation errors
- **InputValidator** - Comprehensive validation utility
  - Email format validation
  - String length validation
  - Positive number validation
  - Date format validation (YYYY-MM-DD)
- **Try-catch blocks** - Graceful error handling in all menu operations

### 🔑 Additional Features
- Auto-generated IDs (starting from 100, incrementing sequentially)
- In-memory data storage using HashMap
- User-friendly menu navigation
- Input validation with descriptive error messages

## Project Structure

```
StudentCourseManagement/
├── src/
│   ├── App.java
│   └── com/airtribe/
│       ├── constants/
│       │   └── MenuOptions.java
│       ├── entity/
│       │   ├── Course.java
│       │   ├── Enrollment.java
│       │   ├── Person.java
│       │   └── Student.java
│       ├── enums/
│       │   ├── CourseStatus.java
│       │   └── EnrollmentStatus.java
│       ├── exception/
│       │   └── InvalidInputException.java
│       ├── learntrack/
│       │   └── StudentCourseManagement.java
│       ├── repository/
│       │   ├── CourseRepository.java
│       │   ├── EnrollmentRepository.java
│       │   └── StudentRepository.java
│       ├── service/
│       │   ├── CourseService.java
│       │   ├── EnrollmentService.java
│       │   └── StudentService.java
│       └── util/
│           ├── IdGenerator.java
│           └── InputValidator.java
├── bin/           (compiled output)
├── lib/           (dependencies)
└── README.md      (this file)
```

## Getting Started

### Prerequisites
- Java 8 or higher
- Compiler: `javac` (included with JDK)

### Compilation

```bash
cd StudentCourseManagement
javac -d bin src/App.java src/com/airtribe/constants/MenuOptions.java \
  src/com/airtribe/entity/*.java src/com/airtribe/enums/*.java \
  src/com/airtribe/exception/*.java src/com/airtribe/repository/*.java \
  src/com/airtribe/service/*.java src/com/airtribe/util/*.java
```

### Running the Application

```bash
java -cp bin App
```

## Usage

### Main Menu
```
=================================
1.Student Management
2.Course Management
3.Enrollment Management
=================================
```

### Student Management Menu
```
1. Add Student      - Create new student with auto-generated ID
2. View Students    - Display all registered students
3. View by ID       - Find specific student by ID
4. Deactivate       - Deactivate a student account
5. Exit             - Return to main menu
```

### Course Management Menu
```
1. Add Course       - Create new course with auto-generated ID
2. View All         - Display all available courses
3. View by ID       - Find specific course by ID
4. Deactivate       - Deactivate a course
5. Exit             - Return to main menu
```

### Enrollment Management Menu
```
1. Add Enrollment   - Enroll student in course
2. View All         - Display all enrollments
3. View by ID       - Find specific enrollment by ID
4. By Student ID    - View enrollments for specific student
5. Update Status    - Change enrollment status
6. Delete           - Remove enrollment
7. Exit             - Return to main menu
```

## Validation Rules

### Student Fields
- **First Name**: 1-50 characters, not empty
- **Last Name**: 1-50 characters, not empty
- **Email**: Valid email format (must contain @)
- **Batch**: Not empty

### Course Fields
- **Course Name**: 2-100 characters
- **Description**: 5-500 characters
- **Duration**: Not empty

### Enrollment Fields
- **Student ID**: Positive number
- **Course ID**: Positive number
- **Enrollment Date**: Format YYYY-MM-DD
- **Status**: Not empty (e.g., Active, Completed)

## Technology Stack

- **Language**: Java 8+
- **Architecture**: Service-Repository Pattern
- **Data Storage**: HashMap (In-memory)
- **Exception Handling**: Custom exceptions
- **Input Processing**: Scanner (console I/O)

## ID Generation

The system uses an auto-incrementing ID generator:
- Start ID: **100**
- Pattern: 100, 101, 102, 103, ... and so on
- Applied to: Students, Courses, and Enrollments
- Prevents manual ID entry errors

## Error Handling

The application includes comprehensive error handling:
- **Input Validation**: All user inputs are validated before processing
- **Exception Handling**: Custom `InvalidInputException` for validation errors
- **User Feedback**: Clear, descriptive error messages
- **Menu Loop Control**: Invalid menu options don't cause infinite loops

## Future Enhancements

- [ ] Database integration (MySQL/PostgreSQL)
- [ ] User authentication and authorization
- [ ] Search and filtering capabilities
- [ ] Export to CSV/PDF
- [ ] Bulk import functionality
- [ ] REST API endpoints
- [ ] Web UI frontend

## License

This project is open source and available under the MIT License.

## Author

Developed for educational purposes.

## Support

For issues or feature requests, please create an issue in the repository.
