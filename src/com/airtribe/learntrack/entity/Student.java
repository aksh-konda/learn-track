package com.airtribe.learntrack.entity;

import com.airtribe.learntrack.constants.AppConstants;

public class Student extends Person {
    private String batch;
    private boolean active;

    // Full constructor
    public Student(int id, String firstName, String lastName, String email, String batch, boolean active) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = active;
    }

    // Constructor without email
    public Student(int id, String firstName, String lastName, String batch, boolean active) {
        super(id, firstName, lastName, AppConstants.EMPTY_STRING);
        this.batch = batch;
        this.active = active;
    }

    // Minimal constructor
    public Student(int id) {
        super(id, AppConstants.EMPTY_STRING, AppConstants.EMPTY_STRING, AppConstants.EMPTY_STRING);
        this.batch = AppConstants.EMPTY_STRING;
        this.active = true;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String getDisplayName() {
        return getFirstName() + AppConstants.SPACE + getLastName() + " (" + batch + ")";
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + getId() +
                ", firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", batch='" + batch + '\'' +
                ", active=" + active +
                '}';
    }
}
