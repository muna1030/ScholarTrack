
package com.scholartrack.model;

import java.time.LocalDateTime;

public class SavedScholarship {

    // Saved scholarship variables
    private int savedId;
    private int userId;
    private int scholarshipId;
    private LocalDateTime savedAt;

    // Constructor
    public SavedScholarship(int savedId, int userId,
            int scholarshipId, LocalDateTime savedAt) {

        this.savedId = savedId;
        this.userId = userId;
        this.scholarshipId = scholarshipId;
        this.savedAt = savedAt;
    }

    // Getters and Setters

    public int getSavedId() {
        return savedId;
    }

    public void setSavedId(int savedId) {
        this.savedId = savedId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getScholarshipId() {
        return scholarshipId;
    }

    public void setScholarshipId(int scholarshipId) {
        this.scholarshipId = scholarshipId;
    }

    public LocalDateTime getSavedAt() {
        return savedAt;
    }

    public void setSavedAt(LocalDateTime savedAt) {
        this.savedAt = savedAt;
    }
}
