package com.airtribe.service;

import java.util.Scanner;
import com.airtribe.entity.Enrollment;
import com.airtribe.repository.EnrollmentRepository;
import com.airtribe.util.IdGenerator;
import com.airtribe.util.InputValidator;
import com.airtribe.exception.InvalidInputException;

public class EnrollmentService {

    Scanner sc = new Scanner(System.in);
    EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

    public void displayEnrollmentMenu() {
        while (true) {
            System.out.println("==================================");
            System.out.println("1.Add Enrollment");
            System.out.println("2.View All Enrollments");
            System.out.println("3.View Enrollment by ID");
            System.out.println("4.View Enrollments by Student ID");
            System.out.println("5.Update Enrollment Status");
            System.out.println("6.Delete Enrollment");
            System.out.println("7.Exit");
            System.out.println("==================================");
            System.out.println("Enter your preference:");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    try {
                        addEnrollment();
                    } catch (InvalidInputException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    enrollmentRepository.viewAllEnrollments();
                    break;
                case 3:
                    System.out.println("Enter Enrollment ID:");
                    int enrollmentId = sc.nextInt();
                    enrollmentRepository.viewEnrollmentById(enrollmentId);
                    break;
                case 4:
                    System.out.println("Enter Student ID:");
                    int studentId = sc.nextInt();
                    enrollmentRepository.viewEnrollmentsByStudentId(studentId);
                    break;
                case 5:
                    System.out.println("Enter Enrollment ID:");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter new status:");
                    String newStatus = sc.nextLine();
                    try {
                        InputValidator.validateNotEmpty(newStatus, "Status");
                        enrollmentRepository.updateEnrollmentStatus(updateId, newStatus);
                    } catch (InvalidInputException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 6:
                    System.out.println("Enter Enrollment ID to delete:");
                    int deleteId = sc.nextInt();
                    enrollmentRepository.deleteEnrollment(deleteId);
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid option. Please enter a valid option (1-7).");
                    continue;
            }
        }
    }

    public void addEnrollment() throws InvalidInputException {
        System.out.println("Enter Enrollment Details:");
        int enrollmentId = IdGenerator.generateId();
        System.out.println("Auto-generated Enrollment ID: " + enrollmentId);

        System.out.println("Student ID:");
        int studentId = sc.nextInt();
        InputValidator.validatePositive(studentId, "Student ID");

        System.out.println("Course ID:");
        int courseId = sc.nextInt();
        InputValidator.validatePositive(courseId, "Course ID");

        sc.nextLine();
        System.out.println("Enrollment Date (YYYY-MM-DD):");
        String enrollmentDate = sc.nextLine();
        InputValidator.validateDateFormat(enrollmentDate);

        System.out.println("Status (e.g., Active, Completed):");
        String status = sc.nextLine();
        InputValidator.validateNotEmpty(status, "Status");

        Enrollment enrollment = new Enrollment(enrollmentId, studentId, courseId, enrollmentDate, status);
        enrollmentRepository.addEnrollment(enrollment);
    }
}
