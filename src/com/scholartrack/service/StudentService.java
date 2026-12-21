
package com.scholartrack.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.scholartrack.database.DBConnection;
import com.scholartrack.model.Student;
import com.scholartrack.util.PasswordUtil;

public class StudentService {

    public boolean registerStudent(Student student, String password) {

        String userSQL = "INSERT INTO users "
                + "(name, email, password_hash, role) "
                + "VALUES (?, ?, ?, 'STUDENT')";

        String profileSQL = "INSERT INTO student_profiles "
                + "(user_id, citizenship, residence, degree_level, "
                + "field_of_study, gpa, graduation_year) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return false;
            }

            con.setAutoCommit(false);

            try {
                // Step 1: Hash password
                String passwordHash =
                        PasswordUtil.hashPassword(password);

                // Step 2: Insert user
                int userId;

                try (PreparedStatement pst = con.prepareStatement(
                        userSQL, Statement.RETURN_GENERATED_KEYS)) {

                    pst.setString(1, student.getName());
                    pst.setString(2, student.getEmail());
                    pst.setString(3, passwordHash);

                    pst.executeUpdate();

                    try (ResultSet rs = pst.getGeneratedKeys()) {
                        if (rs.next()) {
                            userId = rs.getInt(1);
                        } else {
                            throw new SQLException(
                                    "User ID was not generated!");
                        }
                    }
                }

                // Step 3: Insert student profile
                try (PreparedStatement pst =
                        con.prepareStatement(profileSQL)) {

                    pst.setInt(1, userId);
                    pst.setString(2, student.getCitizenship());
                    pst.setString(3, student.getResidence());
                    pst.setString(4, student.getDegreeLevel());
                    pst.setString(5, student.getFieldOfStudy());
                    pst.setDouble(6, student.getGpa());
                    pst.setInt(7, student.getGraduationYear());

                    pst.executeUpdate();
                }

                // Step 4: Commit transaction
                con.commit();

                student.setUserId(userId);

                return true;

            } catch (Exception e) {

                con.rollback();

                System.out.println(
                        "Registration failed: " + e.getMessage());

                return false;
            }

        } catch (SQLException e) {

            System.out.println(
                    "Database error: " + e.getMessage());

            return false;
        }
    }
}
