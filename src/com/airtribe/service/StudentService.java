package com.airtribe.service;

import com.airtribe.entity.Student;
import java.util.Scanner;
import java.util.ArrayList;
import com.airtribe.repository.StudentRepository;
import com.airtribe.util.IdGenerator;
import com.airtribe.util.InputValidator;
import com.airtribe.exception.InvalidInputException;

public class StudentService {

    Scanner sc = new Scanner(System.in);

    StudentRepository studentRepository = new StudentRepository();

    public void displayStudentManagementMenu() {

        System.out.println("=================================");
        System.out.println("1.Add Student");
        System.out.println("2.View Students");
        System.out.println("3.View Student by ID");
        System.out.println("4.Deactivate a Student");
        System.out.println("5.Exit");
        System.out.println("=================================");
        System.out.println("Enter your preference:");

    }

    public void displayMenu(int option) {
        while (true) {
            displayStudentManagementMenu();
            int studentOption = sc.nextInt();
            switch (studentOption) {
                case 1:
                    try {
                        addStudent();
                    } catch (InvalidInputException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    // Logic to view all students
                    studentRepository.viewStudents();
                    break;
                case 3:
                    // Logic to view student by ID
                    System.out.println("Enter Student ID:");
                    int viewbyId = sc.nextInt();
                    studentRepository.viewStudentbyId(viewbyId);
                    break;
                case 4:
                    // Logic to deactivate a student
                    System.out.println("Enter Student ID to deactivate:");
                    int deactivateId = sc.nextInt();
                    studentRepository.deactivateStudent(deactivateId);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option. Please enter a valid option (1-5).");
                    continue;
            }

        }

    }

    public void addStudent() throws InvalidInputException {
        // Logic to add student to the database or list
        System.out.println("Enter Student Details:");
        int id = IdGenerator.generateId();
        System.out.println("Auto-generated ID: " + id);
        sc.nextLine(); // Consume newline

        System.out.println("First Name: ");
        String firstName = sc.nextLine();
        InputValidator.validateLength(firstName, "First Name", 1, 50);

        System.out.println("Last Name: ");
        String lastName = sc.nextLine();
        InputValidator.validateLength(lastName, "Last Name", 1, 50);

        System.out.println("Email: ");
        String email = sc.nextLine();
        InputValidator.validateEmail(email);

        System.out.println("Batch: ");
        String batch = sc.nextLine();
        InputValidator.validateNotEmpty(batch, "Batch");

        boolean isActive = true;
        Student student = new Student(id, firstName, lastName, email, batch, isActive);
        studentRepository.addStudentRepository(student);
    }

}
