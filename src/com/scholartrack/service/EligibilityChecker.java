
package com.scholartrack.service;

import java.time.LocalDate;

import com.scholartrack.model.Student;
import com.scholartrack.model.Scholarship;

public class EligibilityChecker {

    public boolean isEligible(Student student, Scholarship scholarship) {

        // Check scholarship status
        if (!"ACTIVE".equalsIgnoreCase(scholarship.getStatus())) {
            return false;
        }

        // Check deadline
        if (scholarship.getDeadline() != null &&
                scholarship.getDeadline().isBefore(LocalDate.now())) {
            return false;
        }

        // Check GPA
        if (student.getGpa() < scholarship.getMinGpa()) {
            return false;
        }

        // Check degree level
        if (!matches(student.getDegreeLevel(),
                scholarship.getDegreeLevel())) {
            return false;
        }

        // Check field of study
        if (!matches(student.getFieldOfStudy(),
                scholarship.getFieldOfStudy())) {
            return false;
        }

        // Check citizenship / eligibility category
        String category = scholarship.getEligibilityCategory();

        if (category != null &&
                !category.equalsIgnoreCase("All") &&
                !category.equalsIgnoreCase("International Students") &&
                !matches(student.getCitizenship(), category)) {
            return false;
        }

        return true;
    }

    private boolean matches(String studentValue, String requiredValue) {

        if (requiredValue == null ||
                requiredValue.trim().isEmpty() ||
                requiredValue.equalsIgnoreCase("All")) {
            return true;
        }

        return studentValue != null &&
                studentValue.trim().equalsIgnoreCase(requiredValue.trim());
    }
}
