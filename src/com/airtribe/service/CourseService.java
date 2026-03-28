package com.airtribe.service;

import java.util.Scanner;
import com.airtribe.entity.*;
import com.airtribe.repository.*;
import com.airtribe.util.IdGenerator;
import com.airtribe.util.InputValidator;
import com.airtribe.exception.InvalidInputException;

public class CourseService {

    Scanner sc = new Scanner(System.in);
    CourseRepository courseRepository = new CourseRepository();

    public void displayCourseMenu() {
        while (true) {
            System.out.println("==================================");
            System.out.println("1.Add Course");
            System.out.println("2.View All Courses");
            System.out.println("3.View Course by ID");
            System.out.println("4.Deactivate Course");
            System.out.println("5.Exit");
            System.out.println("==================================");
            System.out.println("Enter your preference:");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    try {
                        addNewCourse();
                    } catch (InvalidInputException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    courseRepository.viewAllCourses();
                    break;
                case 3:
                    System.out.println("Enter Course ID:");
                    int courseId = sc.nextInt();
                    courseRepository.viewCourseById(courseId);
                    break;
                case 4:
                    System.out.println("Enter Course ID to deactivate:");
                    int deactivateId = sc.nextInt();
                    courseRepository.deactivateCourse(deactivateId);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option. Please enter a valid option (1-5).");
                    continue;
            }
        }
    }

    public void addNewCourse() throws InvalidInputException {
        System.out.println("Enter Course Details:");
        int id = IdGenerator.generateId();
        System.out.println("Auto-generated Course ID: " + id);
        sc.nextLine();

        System.out.println("Course Name:");
        String courseName = sc.nextLine();
        InputValidator.validateLength(courseName, "Course Name", 2, 100);

        System.out.println("Description:");
        String description = sc.nextLine();
        InputValidator.validateLength(description, "Description", 5, 500);

        System.out.println("Duration in Weeks:");
        String durationInWeeks = sc.nextLine();
        InputValidator.validateNotEmpty(durationInWeeks, "Duration");

        Course course = new Course(id, courseName, description, durationInWeeks);
        courseRepository.courseAddRepository(id, course);
    }

}
