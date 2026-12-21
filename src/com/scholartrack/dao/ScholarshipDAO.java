
package com.scholartrack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.scholartrack.database.DBConnection;
import com.scholartrack.model.Scholarship;

public class ScholarshipDAO {

    // Add a new scholarship
    public boolean addScholarship(Scholarship scholarship) {

        String sql = "INSERT INTO scholarships "
                + "(title, provider, description, amount, degree_level, "
                + "field_of_study, min_gpa, eligibility_category, "
                + "deadline, source_url, last_verified, status) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, scholarship.getTitle());
            pst.setString(2, scholarship.getProvider());
            pst.setString(3, scholarship.getDescription());
            pst.setDouble(4, scholarship.getAmount());
            pst.setString(5, scholarship.getDegreeLevel());
            pst.setString(6, scholarship.getFieldOfStudy());
            pst.setDouble(7, scholarship.getMinGpa());
            pst.setString(8, scholarship.getEligibilityCategory());

            pst.setDate(9, scholarship.getDeadline() != null
                    ? Date.valueOf(scholarship.getDeadline()) : null);

            pst.setString(10, scholarship.getSourceUrl());

            pst.setDate(11, scholarship.getLastVerified() != null
                    ? Date.valueOf(scholarship.getLastVerified()) : null);

            pst.setString(12, scholarship.getStatus());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Scholarship Add Error: " + e.getMessage());
        }

        return false;
    }

    // View all active scholarships
    public List<Scholarship> getAllScholarships() {

        List<Scholarship> scholarships = new ArrayList<>();

        String sql = "SELECT * FROM scholarships "
                   + "WHERE status = 'ACTIVE' "
                   + "ORDER BY deadline ASC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Scholarship scholarship = new Scholarship(
                    rs.getInt("scholarship_id"),
                    rs.getString("title"),
                    rs.getString("provider"),
                    rs.getString("description"),
                    rs.getDouble("amount"),
                    rs.getString("degree_level"),
                    rs.getString("field_of_study"),
                    rs.getDouble("min_gpa"),
                    rs.getString("eligibility_category"),
                    rs.getDate("deadline") != null
                        ? rs.getDate("deadline").toLocalDate() : null,
                    rs.getString("source_url"),
                    rs.getDate("last_verified") != null
                        ? rs.getDate("last_verified").toLocalDate() : null,
                    rs.getString("status")
                );

                scholarships.add(scholarship);
            }

        } catch (SQLException e) {
            System.out.println("Scholarship View Error: " + e.getMessage());
        }

        return scholarships;
    }

    // Search scholarship by title
    public List<Scholarship> searchByTitle(String keyword) {

        List<Scholarship> scholarships = new ArrayList<>();

        String sql = "SELECT * FROM scholarships "
                   + "WHERE title LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "%" + keyword + "%");

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {

                    Scholarship scholarship = new Scholarship(
                        rs.getInt("scholarship_id"),
                        rs.getString("title"),
                        rs.getString("provider"),
                        rs.getString("description"),
                        rs.getDouble("amount"),
                        rs.getString("degree_level"),
                        rs.getString("field_of_study"),
                        rs.getDouble("min_gpa"),
                        rs.getString("eligibility_category"),
                        rs.getDate("deadline") != null
                            ? rs.getDate("deadline").toLocalDate() : null,
                        rs.getString("source_url"),
                        rs.getDate("last_verified") != null
                            ? rs.getDate("last_verified").toLocalDate() : null,
                        rs.getString("status")
                    );

                    scholarships.add(scholarship);
                }
            }

        } catch (SQLException e) {
            System.out.println("Scholarship Search Error: " + e.getMessage());
        }

        return scholarships;
    }

    // Update scholarship
    public boolean updateScholarship(Scholarship scholarship) {

        String sql = "UPDATE scholarships SET title=?, provider=?, "
                + "description=?, amount=?, degree_level=?, "
                + "field_of_study=?, min_gpa=?, eligibility_category=?, "
                + "deadline=?, source_url=?, last_verified=?, status=? "
                + "WHERE scholarship_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, scholarship.getTitle());
            pst.setString(2, scholarship.getProvider());
            pst.setString(3, scholarship.getDescription());
            pst.setDouble(4, scholarship.getAmount());
            pst.setString(5, scholarship.getDegreeLevel());
            pst.setString(6, scholarship.getFieldOfStudy());
            pst.setDouble(7, scholarship.getMinGpa());
            pst.setString(8, scholarship.getEligibilityCategory());

            pst.setDate(9, scholarship.getDeadline() != null
                    ? Date.valueOf(scholarship.getDeadline()) : null);

            pst.setString(10, scholarship.getSourceUrl());

            pst.setDate(11, scholarship.getLastVerified() != null
                    ? Date.valueOf(scholarship.getLastVerified()) : null);

            pst.setString(12, scholarship.getStatus());
            pst.setInt(13, scholarship.getScholarshipId());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Scholarship Update Error: " + e.getMessage());
        }

        return false;
    }

    // Delete scholarship
    public boolean deleteScholarship(int scholarshipId) {

        String sql = "DELETE FROM scholarships "
                   + "WHERE scholarship_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, scholarshipId);

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Scholarship Delete Error: " + e.getMessage());
        }

        return false;
    }

    // Get all active scholarships for eligibility checking
    public List<Scholarship> getActiveScholarships() {

        List<Scholarship> scholarships = new ArrayList<>();

        String sql = "SELECT * FROM scholarships "
                   + "WHERE status = 'ACTIVE'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Scholarship scholarship = new Scholarship(
                    rs.getInt("scholarship_id"),
                    rs.getString("title"),
                    rs.getString("provider"),
                    rs.getString("description"),
                    rs.getDouble("amount"),
                    rs.getString("degree_level"),
                    rs.getString("field_of_study"),
                    rs.getDouble("min_gpa"),
                    rs.getString("eligibility_category"),
                    rs.getDate("deadline") != null
                        ? rs.getDate("deadline").toLocalDate() : null,
                    rs.getString("source_url"),
                    rs.getDate("last_verified") != null
                        ? rs.getDate("last_verified").toLocalDate() : null,
                    rs.getString("status")
                );

                scholarships.add(scholarship);
            }

        } catch (SQLException e) {
            System.out.println("Scholarship Retrieval Error: "
                    + e.getMessage());
        }

        return scholarships;
    }
}
