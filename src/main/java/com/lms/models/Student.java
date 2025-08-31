package com.lms.models;

public class Student extends User {
    private String major;

    public Student(String userId, String name, String email, String major) {
        super(userId, name, email);
        this.major = major;
    }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    @Override
    public String getUserType() {
        return "Student";
    }

    @Override
    public String getDisplayInfo() {
        return String.format("Student ID: %s\nName: %s\nEmail: %s\nMajor: %s", 
                           userId, name, email, major);
    }
}