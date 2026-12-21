
package com.scholartrack.model;

import java.time.LocalDate;

public class Scholarship {

    // Scholarship variables
    private int scholarshipId;
    private String title;
    private String provider;
    private String description;
    private double amount;
    private String degreeLevel;
    private String fieldOfStudy;
    private double minGpa;
    private String eligibilityCategory;
    private LocalDate deadline;
    private String sourceUrl;
    private LocalDate lastVerified;
    private String status;

    // Constructor
    public Scholarship(int scholarshipId, String title,
            String provider, String description, double amount,
            String degreeLevel, String fieldOfStudy,
            double minGpa, String eligibilityCategory,
            LocalDate deadline, String sourceUrl,
            LocalDate lastVerified, String status) {

        this.scholarshipId = scholarshipId;
        this.title = title;
        this.provider = provider;
        this.description = description;
        this.amount = amount;
        this.degreeLevel = degreeLevel;
        this.fieldOfStudy = fieldOfStudy;
        this.minGpa = minGpa;
        this.eligibilityCategory = eligibilityCategory;
        this.deadline = deadline;
        this.sourceUrl = sourceUrl;
        this.lastVerified = lastVerified;
        this.status = status;
    }

    // Getters and Setters

    public int getScholarshipId() {
        return scholarshipId;
    }

    public void setScholarshipId(int scholarshipId) {
        this.scholarshipId = scholarshipId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDegreeLevel() {
        return degreeLevel;
    }

    public void setDegreeLevel(String degreeLevel) {
        this.degreeLevel = degreeLevel;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public double getMinGpa() {
        return minGpa;
    }

    public void setMinGpa(double minGpa) {
        this.minGpa = minGpa;
    }

    public String getEligibilityCategory() {
        return eligibilityCategory;
    }

    public void setEligibilityCategory(String eligibilityCategory) {
        this.eligibilityCategory = eligibilityCategory;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getSourceUrl() {
        return sourceUrl;
    }

    public void setSourceUrl(String sourceUrl) {
        this.sourceUrl = sourceUrl;
    }

    public LocalDate getLastVerified() {
        return lastVerified;
    }

    public void setLastVerified(LocalDate lastVerified) {
        this.lastVerified = lastVerified;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
