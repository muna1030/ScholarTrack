
package com.scholartrack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.scholartrack.database.DBConnection;
import com.scholartrack.model.Student;

public class StudentDAO {

    // Save Student Profile
    public boolean saveProfile(Student student) {

        String sql = "INSERT INTO student_profiles "
                + "(user_id, citizenship, residence, degree_level, "
                + "field_of_study, gpa, graduation_year) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, student.getUserId());
            pst.setString(2, student.getCitizenship());
            pst.setString(3, student.getResidence());
            pst.setString(4, student.getDegreeLevel());
            pst.setString(5, student.getFieldOfStudy());
            pst.setDouble(6, student.getGpa());
            pst.setInt(7, student.getGraduationYear());

            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Profile Save Error: " + e.getMessage());
        }

        return false;
    }

    // Find Complete Student Profile
    public Student findProfileByUserId(int userId) {

        String sql = "SELECT u.user_id, u.name, u.email, "
                + "u.password_hash, u.role, "
                + "sp.citizenship, sp.residence, "
                + "sp.degree_level, sp.field_of_study, "
                + "sp.gpa, sp.graduation_year "
                + "FROM users u "
                + "INNER JOIN student_profiles sp "
                + "ON u.user_id = sp.user_id "
                + "WHERE u.user_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, userId);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                            rs.getInt("user_id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("password_hash"),
                            rs.getString("role"),
                            rs.getString("citizenship"),
                            rs.getString("residence"),
                            rs.getString("degree_level"),
                            rs.getString("field_of_study"),
                            rs.getDouble("gpa"),
                            rs.getInt("graduation_year")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Profile Search Error: " + e.getMessage());
        }

        return null;
    }

    // Get All Registered Students
    public List<Student> getAllStudents() {

        List<Student> students = new ArrayList<>();

        String sql = "SELECT u.user_id, u.name, u.email, "
                + "u.password_hash, u.role, "
                + "sp.citizenship, sp.residence, "
                + "sp.degree_level, sp.field_of_study, "
                + "sp.gpa, sp.graduation_year "
                + "FROM users u "
                + "INNER JOIN student_profiles sp "
                + "ON u.user_id = sp.user_id "
                + "WHERE u.role = 'STUDENT' "
                + "ORDER BY u.user_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Student student = new Student(
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password_hash"),
                        rs.getString("role"),
                        rs.getString("citizenship"),
                        rs.getString("residence"),
                        rs.getString("degree_level"),
                        rs.getString("field_of_study"),
                        rs.getDouble("gpa"),
                        rs.getInt("graduation_year")
                );

                students.add(student);
            }

        } catch (SQLException e) {
            System.out.println("Student List Error: " + e.getMessage());
        }

        return students;
    }
}
