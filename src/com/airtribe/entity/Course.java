package com.airtribe.entity;

public class Course {

    public int id;
    public String courseName;
    public String description;
    public String durationInWeeks;
    public boolean active;

    public Course(int id, String courseName, String description, String durationInWeeks) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = true;
    }

    public boolean getActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Course {" +
                "id=" + id +
                ", courseName='" + courseName + '\'' +
                ", description='" + description + '\'' +
                ", durationInWeeks='" + durationInWeeks + '\'' +
                ", active=" + active +
                '}';
    }
}
