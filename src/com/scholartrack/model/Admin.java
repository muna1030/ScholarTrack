
package com.scholartrack.model;

// Admin is a child class of User
public class Admin extends User {

    // Constructor
    public Admin(int userId, String name, String email,
                 String passwordHash, String role) {

        // Calling parent class constructor
        super(userId, name, email, passwordHash, role);
    }

    // Implementing abstract method
    @Override
    public void displayDashboard() {

        System.out.println("\n===== ADMIN DASHBOARD =====");
        System.out.println("Welcome, " + getName());
        System.out.println("Email: " + getEmail());

        System.out.println("\n1. Manage Scholarships");
        System.out.println("2. View Students");
        System.out.println("3. View Applications");
        System.out.println("4. Verify Scholarship Information");
        System.out.println("5. Logout");
    }
}
