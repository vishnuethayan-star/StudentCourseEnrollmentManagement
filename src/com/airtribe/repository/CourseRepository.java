package com.airtribe.repository;

import java.util.*;
import com.airtribe.entity.Course;;

public class CourseRepository {

    Map<Integer, Course> courseRepo = new HashMap<>();

    public void courseAddRepository(int id, Course course) {
        courseRepo.put(id, course);
        System.out.println("Course Added Successfully!");
    }

    public void viewAllCourses() {
        if (courseRepo.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        for (Map.Entry<Integer, Course> entry : courseRepo.entrySet()) {
            System.out.println("Course ID: " + entry.getKey());
            Course course = entry.getValue();
            System.out.println("Name: " + course.courseName);
            System.out.println("Description: " + course.description);
            System.out.println("Duration: " + course.durationInWeeks + " weeks");
            System.out.println("Active: " + course.active);
            System.out.println("---");
        }
    }

    public void viewCourseById(int id) {
        if (courseRepo.containsKey(id)) {
            Course course = courseRepo.get(id);
            System.out.println("Course ID: " + id);
            System.out.println("Name: " + course.courseName);
            System.out.println("Description: " + course.description);
            System.out.println("Duration: " + course.durationInWeeks + " weeks");
            System.out.println("Active: " + course.active);
        } else {
            System.out.println("Course not found.");
        }
    }

    public void deactivateCourse(int id) {
        if (courseRepo.containsKey(id)) {
            Course course = courseRepo.get(id);
            course.setActive(false);
            System.out.println("Course deactivated successfully!");
            System.out.println("Course ID: " + id);
            System.out.println("Name: " + course.courseName);
            System.out.println("Active: " + course.active);
        } else {
            System.out.println("Course not found.");
        }
    }
}
