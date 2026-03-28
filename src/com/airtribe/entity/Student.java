package com.airtribe.entity;

import java.util.EnumSet;

public class Student extends Person {

    public String batch;
    private boolean isActive;

    public Student(int id, String firstName, String lastName, String email, String batch, boolean isActive) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.isActive = isActive;
    }

    public boolean getisActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    public String toString() {
        return "Student {" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", batch='" + batch + '\'' +
                ", isActive=" + isActive +
                '}';
    }

}
