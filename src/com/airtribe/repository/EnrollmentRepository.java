package com.airtribe.repository;

import java.util.*;
import com.airtribe.entity.Enrollment;

public class EnrollmentRepository {

    Map<Integer, Enrollment> enrollmentRepo = new HashMap<>();

    public void addEnrollment(Enrollment enrollment) {
        enrollmentRepo.put(enrollment.getEnrollmentId(), enrollment);
        System.out.println("Enrollment added successfully!");
    }

    public void viewAllEnrollments() {
        if (enrollmentRepo.isEmpty()) {
            System.out.println("No enrollments available.");
            return;
        }
        for (Map.Entry<Integer, Enrollment> entry : enrollmentRepo.entrySet()) {
            System.out.println("Enrollment ID: " + entry.getKey());
            System.out.println(entry.getValue().toString());
            System.out.println("---");
        }
    }

    public void viewEnrollmentById(int enrollmentId) {
        if (enrollmentRepo.containsKey(enrollmentId)) {
            System.out.println("Enrollment ID: " + enrollmentId);
            System.out.println(enrollmentRepo.get(enrollmentId).toString());
        } else {
            System.out.println("Enrollment not found.");
        }
    }

    public void viewEnrollmentsByStudentId(int studentId) {
        boolean found = false;
        for (Map.Entry<Integer, Enrollment> entry : enrollmentRepo.entrySet()) {
            if (entry.getValue().getStudentId() == studentId) {
                System.out.println(entry.getValue().toString());
                found = true;
            }
        }
        if (!found) {
            System.out.println("No enrollments found for student ID: " + studentId);
        }
    }

    public void updateEnrollmentStatus(int enrollmentId, String newStatus) {
        if (enrollmentRepo.containsKey(enrollmentId)) {
            Enrollment enrollment = enrollmentRepo.get(enrollmentId);
            enrollment.setStatus(newStatus);
            System.out.println("Enrollment status updated successfully!");
            System.out.println(enrollment.toString());
        } else {
            System.out.println("Enrollment not found.");
        }
    }

    public void deleteEnrollment(int enrollmentId) {
        if (enrollmentRepo.containsKey(enrollmentId)) {
            enrollmentRepo.remove(enrollmentId);
            System.out.println("Enrollment deleted successfully!");
        } else {
            System.out.println("Enrollment not found.");
        }
    }
}
