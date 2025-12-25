package com.student.model;

import java.io.Serializable;

/**
 * Represents a Student record with basic information.
 * Implements Serializable for File I/O operations.
 */
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int rollNumber;
    private String name;
    private double marks;
    private String grade;

    public Student(int rollNumber, String name, double marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
        this.grade = calculateGrade(marks);
    }

    // Business Logic: Grade Calculation
    private String calculateGrade(double marks) {
        if (marks >= 90) return "A+";
        if (marks >= 80) return "A";
        if (marks >= 70) return "B";
        if (marks >= 60) return "C";
        if (marks >= 50) return "D";
        return "F";
    }

    // Getters and Setters
    public int getRollNumber() { return rollNumber; }
    public String getName() { return name; }
    public double getMarks() { return marks; }
    public String getGrade() { return grade; }

    public void setName(String name) { this.name = name; }
    public void setMarks(double marks) { 
        this.marks = marks; 
        this.grade = calculateGrade(marks); // Recalculate grade if marks change
    }

    @Override
    public String toString() {
        return String.format("| %-10d | %-20s | %-10.2f | %-5s |", 
                rollNumber, name, marks, grade);
    }
}
