
package com.scholartrack.model;

import com.scholartrack.util.ConsoleColor;

public class Student extends User {

    private String citizenship;
    private String residence;
    private String degreeLevel;
    private String fieldOfStudy;
    private double gpa;
    private int graduationYear;

    // Constructor
    public Student(int userId, String name, String email,
            String passwordHash, String role,
            String citizenship, String residence,
            String degreeLevel, String fieldOfStudy,
            double gpa, int graduationYear) {

        super(userId, name, email, passwordHash, role);

        this.citizenship = citizenship;
        this.residence = residence;
        this.degreeLevel = degreeLevel;
        this.fieldOfStudy = fieldOfStudy;
        this.gpa = gpa;
        this.graduationYear = graduationYear;
    }

    // Getters
    public String getCitizenship() {
        return citizenship;
    }

    public String getResidence() {
        return residence;
    }

    public String getDegreeLevel() {
        return degreeLevel;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public double getGpa() {
        return gpa;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    // Setters
    public void setCitizenship(String citizenship) {
        this.citizenship = citizenship;
    }

    public void setResidence(String residence) {
        this.residence = residence;
    }

    public void setDegreeLevel(String degreeLevel) {
        this.degreeLevel = degreeLevel;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void setGraduationYear(int graduationYear) {
        this.graduationYear = graduationYear;
    }

    // Student Dashboard
    @Override
    public void displayDashboard() {

        System.out.println();

        System.out.println(ConsoleColor.CYAN
                + ConsoleColor.BOLD
                + "STUDENT DASHBOARD"
                + ConsoleColor.RESET);

        // Personal Information
        System.out.println();

        System.out.println(ConsoleColor.SKY_BLUE
                + ConsoleColor.BOLD
                + "PERSONAL INFORMATION"
                + ConsoleColor.RESET);

        System.out.println("Student ID: " + getUserId());
        System.out.println("Welcome, " + getName());
        System.out.println("Email: " + getEmail());

        // Academic Information
        System.out.println();

        System.out.println(ConsoleColor.YELLOW
                + ConsoleColor.BOLD
                + "ACADEMIC INFORMATION"
                + ConsoleColor.RESET);

        System.out.println("Citizenship: " + citizenship);
        System.out.println("Residence: " + residence);
        System.out.println("Degree Level: " + degreeLevel);
        System.out.println("Field of Study: " + fieldOfStudy);
        System.out.println("GPA: " + gpa);
        System.out.println("Graduation Year: " + graduationYear);

        System.out.println();
    }
}
