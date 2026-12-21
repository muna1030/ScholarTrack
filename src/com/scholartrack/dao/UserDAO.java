
package com.scholartrack.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.scholartrack.database.DBConnection;
import com.scholartrack.model.User;
import com.scholartrack.model.Student;
import com.scholartrack.model.Admin;
import com.scholartrack.util.PasswordUtil;

public class UserDAO {

    // Find user by email
    public User findByEmail(String email) {

        String sql = "SELECT * FROM users WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, email);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    int userId = rs.getInt("user_id");
                    String name = rs.getString("name");
                    String userEmail = rs.getString("email");
                    String passwordHash = rs.getString("password_hash");
                    String role = rs.getString("role");

                    if ("STUDENT".equals(role)) {

                        return new Student(
                            userId, name, userEmail, passwordHash, role,
                            "", "", "", "", 0.0, 0
                        );
                    }

                    if ("ADMIN".equals(role)) {

                        return new Admin(
                            userId, name, userEmail, passwordHash, role
                        );
                    }
                }
            }

        } catch (SQLException e) {

            System.out.println(
                "Error finding user: " + e.getMessage()
            );
        }

        return null;
    }

    // Login for both Student and Admin
    public User login(String email, String password) {

        User user = findByEmail(email);

        if (user == null) {
            return null;
        }

        boolean validPassword = PasswordUtil.verifyPassword(
            password, user.getPasswordHash()
        );

        if (validPassword) {
            return user;
        }

        return null;
    }
}
