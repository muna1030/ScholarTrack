
package com.scholartrack.main;

import java.sql.Connection;
import com.scholartrack.database.DBConnection;

public class TestConnection {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection();

        if (con != null) {

            System.out.println("Database Connected Successfully!");

            try {
                con.close();
                System.out.println("Connection Closed Successfully!");

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } else {
            System.out.println("Database Connection Failed!");
        }
    }
}
