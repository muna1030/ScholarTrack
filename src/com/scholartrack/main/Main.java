
package com.scholartrack.main;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

import com.scholartrack.dao.UserDAO;
import com.scholartrack.dao.StudentDAO;
import com.scholartrack.dao.ScholarshipDAO;

import com.scholartrack.model.User;
import com.scholartrack.model.Student;
import com.scholartrack.model.Admin;
import com.scholartrack.model.Scholarship;
import com.scholartrack.model.Application;

import com.scholartrack.service.StudentService;
import com.scholartrack.service.EligibilityService;
import com.scholartrack.service.ApplicationService;

import com.scholartrack.util.ConsoleColor;

public class Main {

    // ================= COLOR METHODS =================

    private static void printHeading(String text) {

        if (text.equals("WELCOME TO SCHOLARTRACK")) {

            System.out.println("\n" + ConsoleColor.SKY_BLUE
                    + ConsoleColor.BOLD + text + ConsoleColor.RESET);

        } else {

            System.out.println("\n" + ConsoleColor.BLUE
                    + ConsoleColor.BOLD + text + ConsoleColor.RESET);
        }
    }

    private static void printSubHeading(String text) {
        System.out.println("\n" + ConsoleColor.CYAN
                + ConsoleColor.BOLD + text + ConsoleColor.RESET);
    }

    private static void printPrompt(String text) {
        System.out.print(ConsoleColor.YELLOW + text + ConsoleColor.RESET);
    }

    private static void printSuccess(String text) {
        System.out.println("\n" + ConsoleColor.GREEN
                + text + ConsoleColor.RESET);
    }

    private static void printError(String text) {
        System.out.println("\n" + ConsoleColor.RED
                + text + ConsoleColor.RESET);
    }

    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            printHeading("WELCOME TO SCHOLARTRACK");

            System.out.println("1. Student");
            System.out.println("2. Admin");
            System.out.println("3. Exit");

            printPrompt("\nEnter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    studentMenu(input);
                    break;

                case 2:
                    adminLogin(input);
                    break;

                case 3:
                    printSuccess("Thank you for using ScholarTrack!");
                    input.close();
                    return;

                default:
                    printError("Invalid choice! Try again.");
            }
        }
    }

    // ================= STUDENT MENU =================

    public static void studentMenu(Scanner input) {

        while (true) {

            printSubHeading("STUDENT MENU");

            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Browse Scholarships");
            System.out.println("4. Search Scholarships");
            System.out.println("5. Apply for Scholarship");
            System.out.println("6. Track Application");
            System.out.println("7. Back to Main Menu");

            printPrompt("\nEnter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    studentRegistration(input);
                    break;

                case 2:
                    studentLogin(input);
                    break;

                case 3:
                    browseScholarships();
                    break;

                case 4:
                    searchScholarships(input);
                    break;

                case 5:
                    printError("Please login first to apply for a scholarship.");
                    break;

                case 6:
                    printError("Please login first to track your application.");
                    break;

                case 7:
                    return;

                default:
                    printError("Invalid choice! Try again.");
            }
        }
    }

    // ================= STUDENT REGISTRATION =================

    public static void studentRegistration(Scanner input) {

        printHeading("STUDENT REGISTRATION");

        printPrompt("Full Name: ");
        String name = input.nextLine();

        printPrompt("Email: ");
        String email = input.nextLine();

        printPrompt("Password: ");
        String password = input.nextLine();

        printPrompt("Citizenship: ");
        String citizenship = input.nextLine();

        printPrompt("Residence: ");
        String residence = input.nextLine();

        printPrompt("Degree Level: ");
        String degreeLevel = input.nextLine();

        printPrompt("Field of Study: ");
        String fieldOfStudy = input.nextLine();

        printPrompt("GPA: ");
        double gpa = input.nextDouble();

        printPrompt("Graduation Year: ");
        int graduationYear = input.nextInt();
        input.nextLine();

        Student student = new Student(
                0, name, email, "", "STUDENT",
                citizenship, residence, degreeLevel,
                fieldOfStudy, gpa, graduationYear
        );

        StudentService service = new StudentService();

        boolean success = service.registerStudent(student, password);

        if (success) {

            printSuccess("REGISTRATION SUCCESSFUL!");

            System.out.println("Student ID: " + student.getUserId());
            System.out.println("Name: " + student.getName());
            System.out.println("Email: " + student.getEmail());

            printSuccess("You can now login to ScholarTrack.");

        } else {

            printError("Registration Failed!");

            System.out.println(
                    "Email may already exist or database error occurred.");
        }
    }

    // ================= STUDENT LOGIN =================

    public static void studentLogin(Scanner input) {

        printHeading("STUDENT LOGIN");

        printPrompt("Email: ");
        String email = input.nextLine();

        printPrompt("Password: ");
        String password = input.nextLine();

        UserDAO userDAO = new UserDAO();
        User user = userDAO.login(email, password);

        if (user != null && user instanceof Student) {

            StudentDAO studentDAO = new StudentDAO();

            Student student =
                    studentDAO.findProfileByUserId(user.getUserId());

            if (student != null) {

                printSuccess("LOGIN SUCCESSFUL!");

                student.displayDashboard();
                studentDashboard(input, student);

            } else {

                printError("Student profile not found!");
            }

        } else {

            printError("Invalid Email or Password!");
        }
    }

    // ================= ADMIN LOGIN =================

    public static void adminLogin(Scanner input) {

        printHeading("ADMIN LOGIN");

        printPrompt("Email: ");
        String email = input.nextLine();

        printPrompt("Password: ");
        String password = input.nextLine();

        UserDAO userDAO = new UserDAO();
        User user = userDAO.login(email, password);

        if (user != null && user instanceof Admin) {

            Admin admin = (Admin) user;

            printSuccess("ADMIN LOGIN SUCCESSFUL!");

            adminDashboard(input, admin);

        } else {

            printError("Invalid Admin Email or Password!");
        }
    }

    // ================= ADMIN DASHBOARD =================

    public static void adminDashboard(Scanner input, Admin admin) {

        while (true) {

            admin.displayDashboard();

            printPrompt("\nEnter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    manageScholarships(input);
                    break;

                case 2:
                    System.out.println(
                            "\nStudent Management will be implemented next.");
                    break;

                case 3:
                    System.out.println(
                            "\nApplication Management will be implemented next.");
                    break;

                case 4:
                    System.out.println(
                            "\nScholarship Verification will be implemented next.");
                    break;

                case 5:
                    printSuccess("Admin logged out successfully!");
                    return;

                default:
                    printError("Invalid choice! Try again.");
            }
        }
    }

    // ================= MANAGE SCHOLARSHIPS =================

    public static void manageScholarships(Scanner input) {

        ScholarshipDAO scholarshipDAO = new ScholarshipDAO();

        while (true) {

            printSubHeading("MANAGE SCHOLARSHIPS");

            System.out.println("1. Add Scholarship");
            System.out.println("2. View All Scholarships");
            System.out.println("3. Update Scholarship");
            System.out.println("4. Delete Scholarship");
            System.out.println("5. Back to Admin Dashboard");

            printPrompt("\nEnter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    addScholarship(input, scholarshipDAO);
                    break;

                case 2:
                    viewAllScholarships(scholarshipDAO);
                    break;

                case 3:
                    updateScholarship(input, scholarshipDAO);
                    break;

                case 4:
                    deleteScholarship(input, scholarshipDAO);
                    break;

                case 5:
                    return;

                default:
                    printError("Invalid choice!");
            }
        }
    }

    // ================= ADD SCHOLARSHIP =================

    public static void addScholarship(
            Scanner input, ScholarshipDAO scholarshipDAO) {

        try {

            printHeading("ADD SCHOLARSHIP");

            printPrompt("Scholarship Title: ");
            String title = input.nextLine();

            printPrompt("Provider: ");
            String provider = input.nextLine();

            printPrompt("Description: ");
            String description = input.nextLine();

            printPrompt("Amount: ");
            double amount = input.nextDouble();
            input.nextLine();

            printPrompt("Degree Level: ");
            String degreeLevel = input.nextLine();

            printPrompt("Field of Study: ");
            String fieldOfStudy = input.nextLine();

            printPrompt("Minimum GPA: ");
            double minGpa = input.nextDouble();
            input.nextLine();

            printPrompt("Eligibility Category: ");
            String category = input.nextLine();

            printPrompt("Deadline (YYYY-MM-DD): ");
            LocalDate deadline = LocalDate.parse(input.nextLine());

            printPrompt("Source URL: ");
            String sourceUrl = input.nextLine();

            LocalDate lastVerified = LocalDate.now();

            String status = "ACTIVE";

            Scholarship scholarship = new Scholarship(
                    0, title, provider, description, amount,
                    degreeLevel, fieldOfStudy, minGpa,
                    category, deadline, sourceUrl,
                    lastVerified, status
            );

            boolean success =
                    scholarshipDAO.addScholarship(scholarship);

            if (success) {

                printSuccess("Scholarship added successfully!");

            } else {

                printError("Failed to add scholarship.");
            }

        } catch (NumberFormatException | DateTimeParseException e) {

            printError("Invalid number or date format!");
            System.out.println("Please use YYYY-MM-DD for the deadline.");
        }
    }

    // ================= VIEW ALL SCHOLARSHIPS =================

    public static void viewAllScholarships(
            ScholarshipDAO scholarshipDAO) {

        List<Scholarship> scholarships =
                scholarshipDAO.getAllScholarships();

        printHeading("ALL SCHOLARSHIPS");

        if (scholarships.isEmpty()) {

            System.out.println("No scholarships found.");
            return;
        }

        for (Scholarship scholarship : scholarships) {

            displayScholarship(scholarship);
        }

        System.out.println("\nEnd of Scholarship List.");
    }

    // ================= UPDATE SCHOLARSHIP =================

    public static void updateScholarship(
            Scanner input, ScholarshipDAO scholarshipDAO) {

        try {

            printHeading("UPDATE SCHOLARSHIP");

            printPrompt("Enter Scholarship ID: ");
            int scholarshipId = input.nextInt();
            input.nextLine();

            printPrompt("Scholarship Title: ");
            String title = input.nextLine();

            printPrompt("Provider: ");
            String provider = input.nextLine();

            printPrompt("Description: ");
            String description = input.nextLine();

            printPrompt("Amount: ");
            double amount = input.nextDouble();
            input.nextLine();

            printPrompt("Degree Level: ");
            String degreeLevel = input.nextLine();

            printPrompt("Field of Study: ");
            String fieldOfStudy = input.nextLine();

            printPrompt("Minimum GPA: ");
            double minGpa = input.nextDouble();
            input.nextLine();

            printPrompt("Eligibility Category: ");
            String category = input.nextLine();

            printPrompt("Deadline (YYYY-MM-DD): ");
            LocalDate deadline = LocalDate.parse(input.nextLine());

            printPrompt("Source URL: ");
            String sourceUrl = input.nextLine();

            LocalDate lastVerified = LocalDate.now();

            printPrompt("Status (ACTIVE/INACTIVE): ");
            String status = input.nextLine();

            Scholarship scholarship = new Scholarship(
                    scholarshipId, title, provider, description,
                    amount, degreeLevel, fieldOfStudy, minGpa,
                    category, deadline, sourceUrl,
                    lastVerified, status
            );

            boolean success =
                    scholarshipDAO.updateScholarship(scholarship);

            if (success) {

                printSuccess("Scholarship updated successfully!");

            } else {

                printError("Scholarship update failed. Check the ID.");
            }

        } catch (NumberFormatException | DateTimeParseException e) {

            printError("Invalid number or date format!");
        }
    }

    // ================= DELETE SCHOLARSHIP =================

    public static void deleteScholarship(
            Scanner input, ScholarshipDAO scholarshipDAO) {

        printHeading("DELETE SCHOLARSHIP");

        printPrompt("Enter Scholarship ID: ");
        int scholarshipId = input.nextInt();
        input.nextLine();

        printPrompt(
                "Are you sure you want to delete this scholarship? (yes/no): ");

        String confirmation = input.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {

            boolean success =
                    scholarshipDAO.deleteScholarship(scholarshipId);

            if (success) {

                printSuccess("Scholarship deleted successfully!");

            } else {

                printError("Scholarship deletion failed. Check the ID.");
            }

        } else {

            System.out.println("\nDelete operation cancelled.");
        }
    }

    // ================= STUDENT DASHBOARD =================

    public static void studentDashboard(
            Scanner input, Student student) {

        while (true) {

            printSubHeading("STUDENT DASHBOARD MENU");

            System.out.println("1. View My Profile");
            System.out.println("2. Browse Scholarships");
            System.out.println("3. Search Scholarships");
            System.out.println("4. Check My Eligibility");
            System.out.println("5. Apply for Scholarship");
            System.out.println("6. Track Application");
            System.out.println("7. Logout");

            printPrompt("\nEnter your choice: ");

            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    student.displayDashboard();
                    break;

                case 2:
                    browseScholarships();
                    break;

                case 3:
                    searchScholarships(input);
                    break;

                case 4:
                    checkEligibility(student);
                    break;

                case 5:
                    applyForScholarship(input, student);
                    break;

                case 6:
                    trackApplication(student);
                    break;

                case 7:
                    printSuccess("Logged out successfully!");
                    return;

                default:
                    printError("Invalid choice! Try again.");
            }
        }
    }

    // ================= BROWSE SCHOLARSHIPS =================

    public static void browseScholarships() {

        ScholarshipDAO scholarshipDAO = new ScholarshipDAO();

        List<Scholarship> scholarships =
                scholarshipDAO.getAllScholarships();

        printHeading("AVAILABLE SCHOLARSHIPS");

        if (scholarships.isEmpty()) {

            System.out.println("No scholarships available right now.");
            return;
        }

        for (Scholarship scholarship : scholarships) {

            displayScholarship(scholarship);
        }

        System.out.println("\nEnd of Scholarship List.");
    }

    // ================= SEARCH SCHOLARSHIPS =================

    public static void searchScholarships(Scanner input) {

        printPrompt("\nEnter scholarship title to search: ");

        String keyword = input.nextLine();

        ScholarshipDAO scholarshipDAO = new ScholarshipDAO();

        List<Scholarship> scholarships =
                scholarshipDAO.searchByTitle(keyword);

        if (scholarships.isEmpty()) {

            printError("No matching scholarships found.");
            return;
        }

        printHeading("SEARCH RESULTS");

        for (Scholarship scholarship : scholarships) {

            displayScholarship(scholarship);
        }
    }

    // ================= CHECK ELIGIBILITY =================

    public static void checkEligibility(Student student) {

        EligibilityService eligibilityService =
                new EligibilityService();

        List<Scholarship> eligibleScholarships =
                eligibilityService.getEligibleScholarships(student);

        printHeading("SMART SCHOLARSHIP ELIGIBILITY CHECKER");

        System.out.println("Student Name: " + student.getName());
        System.out.println("GPA: " + student.getGpa());
        System.out.println("Degree Level: " + student.getDegreeLevel());
        System.out.println("Field of Study: " + student.getFieldOfStudy());

        System.out.println("\nTotal Eligible Scholarships: "
                + eligibleScholarships.size());

        if (eligibleScholarships.isEmpty()) {

            printError("No matching scholarships found.");
            return;
        }

        printSubHeading("YOUR MATCHING SCHOLARSHIPS");

        for (Scholarship scholarship : eligibleScholarships) {

            displayScholarship(scholarship);
        }

        printSuccess("Eligibility checking completed.");
    }

    // ================= APPLY FOR SCHOLARSHIP =================

    public static void applyForScholarship(
            Scanner input, Student student) {

        EligibilityService eligibilityService =
                new EligibilityService();

        List<Scholarship> eligibleScholarships =
                eligibilityService.getEligibleScholarships(student);

        printHeading("APPLY FOR SCHOLARSHIP");

        if (eligibleScholarships.isEmpty()) {

            printError(
                    "You are not eligible for any available scholarship.");
            return;
        }

        printSubHeading("YOUR ELIGIBLE SCHOLARSHIPS");

        for (Scholarship scholarship : eligibleScholarships) {

            System.out.println(
                    "\nScholarship ID: "
                    + scholarship.getScholarshipId());

            System.out.println("Title: " + scholarship.getTitle());
            System.out.println("Provider: " + scholarship.getProvider());
            System.out.println("Amount: " + scholarship.getAmount());
        }

        printPrompt("\nEnter Scholarship ID to apply: ");

        int scholarshipId = input.nextInt();
        input.nextLine();

        Scholarship selectedScholarship = null;

        for (Scholarship scholarship : eligibleScholarships) {

            if (scholarship.getScholarshipId() == scholarshipId) {

                selectedScholarship = scholarship;
                break;
            }
        }

        if (selectedScholarship == null) {

            printError(
                    "Invalid Scholarship ID or you are not eligible.");
            return;
        }

        ApplicationService applicationService =
                new ApplicationService();

        String result = applicationService.apply(
                student, selectedScholarship);

        if (result.toLowerCase().contains("success")) {

            printSuccess(result);

        } else {

            printError(result);
        }
    }

    // ================= TRACK APPLICATION =================

    public static void trackApplication(Student student) {

        ApplicationService applicationService =
                new ApplicationService();

        List<Application> applications =
                applicationService.getApplicationsByUserId(
                        student.getUserId());

        printHeading("MY APPLICATIONS");

        if (applications.isEmpty()) {

            System.out.println(
                    "You have not applied for any scholarship yet.");
            return;
        }

        for (Application application : applications) {

            System.out.println("\nApplication ID: "
                    + application.getApplicationId());

            System.out.println("Scholarship ID: "
                    + application.getScholarshipId());

            System.out.println("Scholarship Title: "
                    + application.getScholarshipTitle());

            System.out.println("Provider: "
                    + application.getScholarshipProvider());

            System.out.println("Status: "
                    + application.getApplicationStatus());

            System.out.println("Application Date: "
                    + application.getCreatedAt());

            System.out.println("--------------------------------");
        }
    }

    // ================= DISPLAY SCHOLARSHIP =================

    public static void displayScholarship(Scholarship scholarship) {

        System.out.println("\nScholarship ID: "
                + scholarship.getScholarshipId());

        System.out.println("Title: " + scholarship.getTitle());
        System.out.println("Provider: " + scholarship.getProvider());
        System.out.println("Description: " + scholarship.getDescription());
        System.out.println("Amount: " + scholarship.getAmount());
        System.out.println("Degree Level: " + scholarship.getDegreeLevel());
        System.out.println("Field of Study: " + scholarship.getFieldOfStudy());
        System.out.println("Minimum GPA: " + scholarship.getMinGpa());
        System.out.println("Eligibility: "
                + scholarship.getEligibilityCategory());
        System.out.println("Deadline: " + scholarship.getDeadline());
        System.out.println("Source URL: " + scholarship.getSourceUrl());
        System.out.println("Status: " + scholarship.getStatus());
    }
}
