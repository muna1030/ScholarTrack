
package com.scholartrack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.scholartrack.database.DBConnection;
import com.scholartrack.model.Application;

public class ApplicationDAO {

    // Check whether student has already applied
    public boolean hasApplied(int userId, int scholarshipId) {

        String sql = "SELECT application_id FROM applications "
                   + "WHERE user_id = ? AND scholarship_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, scholarshipId);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            System.out.println("Error checking application!");
            e.printStackTrace();
        }

        return false;
    }

    // Apply for scholarship
    public boolean applyForScholarship(Application application) {

        String sql = "INSERT INTO applications "
                   + "(user_id, scholarship_id, application_status, notes) "
                   + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, application.getUserId());
            ps.setInt(2, application.getScholarshipId());
            ps.setString(3, application.getApplicationStatus());
            ps.setString(4, application.getNotes());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error submitting application!");
            e.printStackTrace();
        }

        return false;
    }

    // Get applications by student ID
    public List<Application> getApplicationsByUserId(int userId) {

        List<Application> applications = new ArrayList<>();

        String sql = "SELECT a.application_id, a.user_id, "
                   + "a.scholarship_id, a.application_status, "
                   + "a.notes, a.created_at, a.updated_at, "
                   + "s.title AS scholarship_title, "
                   + "s.provider AS scholarship_provider "
                   + "FROM applications a "
                   + "INNER JOIN scholarships s "
                   + "ON a.scholarship_id = s.scholarship_id "
                   + "WHERE a.user_id = ? "
                   + "ORDER BY a.created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Application application = new Application();

                    application.setApplicationId(
                            rs.getInt("application_id"));

                    application.setUserId(
                            rs.getInt("user_id"));

                    application.setScholarshipId(
                            rs.getInt("scholarship_id"));

                    application.setScholarshipTitle(
                            rs.getString("scholarship_title"));

                    application.setScholarshipProvider(
                            rs.getString("scholarship_provider"));

                    application.setApplicationStatus(
                            rs.getString("application_status"));

                    application.setNotes(
                            rs.getString("notes"));

                    application.setCreatedAt(
                            rs.getTimestamp("created_at"));

                    application.setUpdatedAt(
                            rs.getTimestamp("updated_at"));

                    applications.add(application);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving applications!");
            e.printStackTrace();
        }

        return applications;
    }

    // Get all applications for Admin
    public List<Application> getAllApplications() {

        List<Application> applications = new ArrayList<>();

        String sql = "SELECT a.application_id, a.user_id, "
                   + "a.scholarship_id, a.application_status, "
                   + "a.notes, a.created_at, a.updated_at, "
                   + "u.name AS student_name, "
                   + "s.title AS scholarship_title, "
                   + "s.provider AS scholarship_provider "
                   + "FROM applications a "
                   + "INNER JOIN users u "
                   + "ON a.user_id = u.user_id "
                   + "INNER JOIN scholarships s "
                   + "ON a.scholarship_id = s.scholarship_id "
                   + "ORDER BY a.created_at DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Application application = new Application();

                application.setApplicationId(
                        rs.getInt("application_id"));

                application.setUserId(
                        rs.getInt("user_id"));

                application.setScholarshipId(
                        rs.getInt("scholarship_id"));

                application.setStudentName(
                        rs.getString("student_name"));

                application.setScholarshipTitle(
                        rs.getString("scholarship_title"));

                application.setScholarshipProvider(
                        rs.getString("scholarship_provider"));

                application.setApplicationStatus(
                        rs.getString("application_status"));

                application.setNotes(
                        rs.getString("notes"));

                application.setCreatedAt(
                        rs.getTimestamp("created_at"));

                application.setUpdatedAt(
                        rs.getTimestamp("updated_at"));

                applications.add(application);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving all applications!");
            e.printStackTrace();
        }

        return applications;
    }
}
