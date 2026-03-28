package com.airtribe.constants;

import java.util.Scanner;
import com.airtribe.entity.Student;
import com.airtribe.service.StudentService;
import com.airtribe.service.CourseService;
import com.airtribe.service.EnrollmentService;
import com.airtribe.repository.StudentRepository;

public class MenuOptions {

    Scanner sc = new Scanner(System.in);

    public void displayMainMenu() {
        while (true) {
            System.out.println("=================================");
            System.out.println("1.Student Management");
            System.out.println("2.Course Management");
            System.out.println("3.Enrollment Management");
            System.out.println("=================================");
            System.out.println("Enter your option: ");
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    StudentService studentService = new StudentService();
                    studentService.displayMenu(option);
                    break;
                case 2:
                    CourseService courseService = new CourseService();
                    courseService.displayCourseMenu();
                    break;
                case 3:
                    EnrollmentService enrollmentService = new EnrollmentService();
                    enrollmentService.displayEnrollmentMenu();
                    break;
                default:
                    System.out.println("Invalid option. Please enter a valid option (1-3).");
                    continue;
            }
        }
    }

}
