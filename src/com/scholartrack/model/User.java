
package com.scholartrack.model;

// Abstract parent class
public abstract class User {

    // Private variables (Encapsulation)
    private int userId;
    private String name;
    private String email;
    private String passwordHash;
    private String role;

    // Constructor
    public User(int userId, String name, String email,
                String passwordHash, String role) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    // Getter and Setter methods

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getRole() {
        return role;
    }

    // Abstract method
    public abstract void displayDashboard();
}
