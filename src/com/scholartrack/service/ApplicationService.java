
package com.scholartrack.service;

import java.util.List;

import com.scholartrack.dao.ApplicationDAO;
import com.scholartrack.model.Application;
import com.scholartrack.model.Student;
import com.scholartrack.model.Scholarship;

public class ApplicationService {

    private ApplicationDAO applicationDAO;
    private EligibilityChecker eligibilityChecker;

    public ApplicationService() {
        applicationDAO = new ApplicationDAO();
        eligibilityChecker = new EligibilityChecker();
    }

    public String apply(Student student, Scholarship scholarship) {

        if (!eligibilityChecker.isEligible(student, scholarship)) {
            return "You are not eligible for this scholarship!";
        }

        if (applicationDAO.hasApplied(
                student.getUserId(), scholarship.getScholarshipId())) {
            return "You have already applied for this scholarship!";
        }

        Application application = new Application();

        application.setUserId(student.getUserId());
        application.setScholarshipId(scholarship.getScholarshipId());
        application.setApplicationStatus("SAVED");
        application.setNotes("Application created by student.");

        boolean success = applicationDAO.applyForScholarship(application);

        if (success) {
            return "Application saved successfully!";
        }

        return "Application could not be saved. Please try again.";
    }

    public List<Application> getApplicationsByUserId(int userId) {
        return applicationDAO.getApplicationsByUserId(userId);
    }
}
