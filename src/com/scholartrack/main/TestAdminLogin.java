package com.scholartrack.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.scholartrack.database.DBConnection;
import com.scholartrack.util.PasswordUtil;

public class TestAdminLogin {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Admin Password: ");
        String password = sc.nextLine();

        String sql = "SELECT password_hash FROM users "
                   + "WHERE email = ? AND role = 'ADMIN'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "admin@scholartrack.com");

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {

                String storedHash = rs.getString("password_hash");

                System.out.println("Hash Found: YES");
                System.out.println("Hash Length: " + storedHash.length());

                boolean result = PasswordUtil.verifyPassword(
                    password, storedHash
                );

                System.out.println("Password Match: " + result);

            } else {
                System.out.println("Admin Not Found!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}