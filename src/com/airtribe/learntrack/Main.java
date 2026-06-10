package com.airtribe.learntrack;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        runMainMenu();
        scanner.close();
    }

    private static void runMainMenu() {
        boolean running = true;
        while (running) {
            printMainMenu();
            try {
                int choice = getUserChoice();
                switch (choice) {
                    case 1:
                        runStudentManagementMenu();
                        break;
                    case 2:
                        runCourseManagementMenu();
                        break;
                    case 3:
                        runEnrollmentManagementMenu();
                        break;
                    case 4:
                        System.out.println("Thank you for using LearnTrack. Goodbye!");
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid option. Please select a valid menu option.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Invalid input. Please enter a valid integer.");
            }
        }
    }

    private static void runStudentManagementMenu() {
        System.out.println("\n=== Student Management ===");
        System.out.println("(To be implemented)");
    }

    private static void runCourseManagementMenu() {
        System.out.println("\n=== Course Management ===");
        System.out.println("(To be implemented)");
    }

    private static void runEnrollmentManagementMenu() {
        System.out.println("\n=== Enrollment Management ===");
        System.out.println("(To be implemented)");
    }

    private static void printMainMenu() {
        System.out.println("\n=== LearnTrack Management System ===");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");
    }

    private static int getUserChoice() {
        String input = scanner.nextLine();
        return Integer.parseInt(input);
    }
}
