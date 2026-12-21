
package com.scholartrack.model;

public class Document {

    // Document variables
    private int documentId;
    private int applicationId;
    private String documentName;
    private boolean completed;
    private String notes;

    // Constructor
    public Document(int documentId, int applicationId,
            String documentName, boolean completed,
            String notes) {

        this.documentId = documentId;
        this.applicationId = applicationId;
        this.documentName = documentName;
        this.completed = completed;
        this.notes = notes;
    }

    // Getters and Setters

    public int getDocumentId() {
        return documentId;
    }

    public void setDocumentId(int documentId) {
        this.documentId = documentId;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
