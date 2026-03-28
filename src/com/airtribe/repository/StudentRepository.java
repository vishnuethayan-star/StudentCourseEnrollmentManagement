package com.airtribe.repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import com.airtribe.entity.Student;

public class StudentRepository {

    Map<Integer, Student> studentsRepo = new HashMap<>();

    public void addStudentRepository(Student student) {

        studentsRepo.put(student.id, student);

        System.out.println("Student added successfully!");
    }

    public void viewStudents() {
        // Logic to view all students from the database or list
        for (Map.Entry<Integer, Student> entry : studentsRepo.entrySet()) {
            System.out.println("Id :" + entry.getKey());
            System.out.println(entry.getValue().toString());

        }
    }

    public void viewStudentbyId(int id) {
        System.out.println(studentsRepo.get(id).toString());
    }

    public void deactivateStudent(int id) {
        Student student = studentsRepo.get(id);
        student.setActive(false);
        System.out.println("Student Deactivated Successfully");
        System.out.println(studentsRepo.get(id).toString());

    }

}
