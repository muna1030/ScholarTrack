package com.scholartrack.main;

import java.util.Scanner;
import com.scholartrack.util.PasswordUtil;

public class GenerateAdminHash {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter New Admin Password: ");
        String password = sc.nextLine();

        String hash = PasswordUtil.hashPassword(password);

        System.out.println("\nGenerated Password Hash:");
        System.out.println(hash);

        sc.close();
    }
}