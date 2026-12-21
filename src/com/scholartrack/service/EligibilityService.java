
package com.scholartrack.service;

import java.util.ArrayList;
import java.util.List;

import com.scholartrack.dao.ScholarshipDAO;
import com.scholartrack.model.Student;
import com.scholartrack.model.Scholarship;

public class EligibilityService {

    private ScholarshipDAO scholarshipDAO;
    private EligibilityChecker eligibilityChecker;

    public EligibilityService() {
        scholarshipDAO = new ScholarshipDAO();
        eligibilityChecker = new EligibilityChecker();
    }

    public List<Scholarship> getEligibleScholarships(Student student) {

        List<Scholarship> eligibleScholarships = new ArrayList<>();

        List<Scholarship> allScholarships =
                scholarshipDAO.getActiveScholarships();

        for (Scholarship scholarship : allScholarships) {

            if (eligibilityChecker.isEligible(student, scholarship)) {
                eligibleScholarships.add(scholarship);
            }
        }

        return eligibleScholarships;
    }

    public int getEligibleCount(Student student) {

        return getEligibleScholarships(student).size();
    }
}
