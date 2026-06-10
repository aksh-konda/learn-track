package com.airtribe.learntrack;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.InputValidator;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();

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
                        printSuccess("Thank you for using LearnTrack. Goodbye!");
                        running = false;
                        break;
                    default:
                        printError("Invalid option. Please select a valid menu option.");
                }
            } catch (InvalidInputException e) {
                printError("Invalid input. " + e.getMessage());
            }
        }
    }

    private static void runStudentManagementMenu() {
        boolean inStudentMenu = true;
        while (inStudentMenu) {
            printSection("Student Management");
            System.out.println("1. Add new student");
            System.out.println("2. View all students");
            System.out.println("3. Search by ID");
            System.out.println("4. Update student");
            System.out.println("5. Deactivate student");
            System.out.println("6. Activate student");
            System.out.println("7. Back to main menu");

            try {
                int choice = getUserChoice();
                switch (choice) {
                    case 1:
                        addStudentFlow();
                        break;
                    case 2:
                        printStudentList(studentService.listAllStudents());
                        break;
                    case 3:
                        printSection("Search Student");
                        Student student = studentService.findStudentById(promptForInt("Enter student ID: "));
                        System.out.println(student);
                        break;
                    case 4:
                        updateStudentFlow();
                        break;
                    case 5:
                        studentService.deactivateStudent(promptForInt("Enter student ID to deactivate: "));
                        printSuccess("Student deactivated successfully.");
                        break;
                    case 6:
                        studentService.activateStudent(promptForInt("Enter student ID to activate: "));
                        printSuccess("Student activated successfully.");
                        break;
                    case 7:
                        inStudentMenu = false;
                        break;
                    default:
                        printError("Invalid option. Please select a valid menu option.");
                }
            } catch (EntityNotFoundException e) {
                printError("Entity not found. " + e.getMessage());
            } catch (InvalidInputException e) {
                printError("Invalid input. " + e.getMessage());
            } catch (NumberFormatException e) {
                printError("Invalid number format. Please enter a valid integer.");
            }
        }
    }

    private static void runCourseManagementMenu() {
        boolean inCourseMenu = true;
        while (inCourseMenu) {
            printSection("Course Management");
            System.out.println("1. Add new course");
            System.out.println("2. View all courses");
            System.out.println("3. Search by ID");
            System.out.println("4. Update course");
            System.out.println("5. Deactivate course");
            System.out.println("6. Activate course");
            System.out.println("7. Back to main menu");

            try {
                int choice = getUserChoice();
                switch (choice) {
                    case 1:
                        addCourseFlow();
                        break;
                    case 2:
                        printCourseList(courseService.listAllCourses());
                        break;
                    case 3:
                        printSection("Search Course");
                        Course course = courseService.findCourseById(promptForInt("Enter course ID: "));
                        System.out.println(course);
                        break;
                    case 4:
                        updateCourseFlow();
                        break;
                    case 5:
                        courseService.deactivateCourse(promptForInt("Enter course ID to deactivate: "));
                        printSuccess("Course deactivated successfully.");
                        break;
                    case 6:
                        courseService.activateCourse(promptForInt("Enter course ID to activate: "));
                        printSuccess("Course activated successfully.");
                        break;
                    case 7:
                        inCourseMenu = false;
                        break;
                    default:
                        printError("Invalid option. Please select a valid menu option.");
                }
            } catch (EntityNotFoundException e) {
                printError("Entity not found. " + e.getMessage());
            } catch (InvalidInputException e) {
                printError("Invalid input. " + e.getMessage());
            } catch (NumberFormatException e) {
                printError("Invalid number format. Please enter a valid integer.");
            }
        }
    }

    private static void runEnrollmentManagementMenu() {
        boolean inEnrollmentMenu = true;
        while (inEnrollmentMenu) {
            printSection("Enrollment Management");
            System.out.println("1. Enroll student");
            System.out.println("2. View enrollments by student");
            System.out.println("3. View all enrollments");
            System.out.println("4. Mark completed");
            System.out.println("5. Mark cancelled");
            System.out.println("6. Back to main menu");

            try {
                int choice = getUserChoice();
                switch (choice) {
                    case 1:
                        enrollStudentFlow();
                        break;
                    case 2:
                        int studentId = promptForInt("Enter student ID: ");
                        printEnrollmentList(enrollmentService.listEnrollmentsByStudent(studentId));
                        break;
                    case 3:
                        printEnrollmentList(enrollmentService.getAllEnrollments());
                        break;
                    case 4:
                        enrollmentService.markEnrollmentCompleted(promptForInt("Enter enrollment ID to mark completed: "));
                        printSuccess("Enrollment marked as completed.");
                        break;
                    case 5:
                        enrollmentService.markEnrollmentCancelled(promptForInt("Enter enrollment ID to mark cancelled: "));
                        printSuccess("Enrollment marked as cancelled.");
                        break;
                    case 6:
                        inEnrollmentMenu = false;
                        break;
                    default:
                        printError("Invalid option. Please select a valid menu option.");
                }
            } catch (EntityNotFoundException e) {
                printError("Entity not found. " + e.getMessage());
            } catch (InvalidInputException e) {
                printError("Invalid input. " + e.getMessage());
            } catch (NumberFormatException e) {
                printError("Invalid number format. Please enter a valid integer.");
            }
        }
    }

    private static void printMainMenu() {
        printSection("LearnTrack Management System");
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
    }

    private static int getUserChoice() {
        return promptForInt("Enter your choice: ");
    }

    private static void addStudentFlow() {
        printSection("Add Student");
        Student student = studentService.addStudent(
                promptForText("First name: "),
                promptForText("Last name: "),
                promptForOptionalText("Email: "),
                promptForText("Batch: ")
        );
        printSuccess("Student added successfully with ID " + student.getId() + ".");
    }

    private static void updateStudentFlow() {
        printSection("Update Student");
        int studentId = promptForInt("Enter student ID to update: ");
        Student existingStudent = studentService.findStudentById(studentId);
        System.out.println("Current details: " + existingStudent);

        studentService.updateStudent(
                studentId,
                promptForText("New first name: "),
                promptForText("New last name: "),
                promptForOptionalText("New email: "),
                promptForText("New batch: ")
        );
        printSuccess("Student updated successfully.");
    }

    private static void addCourseFlow() {
        printSection("Add Course");
        Course course = courseService.addCourse(
                promptForText("Course name: "),
                promptForOptionalText("Description: "),
                promptForInt("Duration in weeks: ")
        );
        printSuccess("Course added successfully with ID " + course.getId() + ".");
    }

    private static void updateCourseFlow() {
        printSection("Update Course");
        int courseId = promptForInt("Enter course ID to update: ");
        Course existingCourse = courseService.findCourseById(courseId);
        System.out.println("Current details: " + existingCourse);

        courseService.updateCourse(
                courseId,
                promptForText("New course name: "),
                promptForOptionalText("New description: "),
                promptForInt("New duration in weeks: ")
        );
        printSuccess("Course updated successfully.");
    }

    private static void enrollStudentFlow() {
        printSection("Enroll Student");
        Enrollment enrollment = enrollmentService.enrollStudent(
                promptForInt("Enter student ID: "),
                promptForInt("Enter course ID: "),
                promptForText("Enter enrollment date: ")
        );
        printSuccess("Enrollment created successfully with ID " + enrollment.getId() + ".");
    }

    private static void printStudentList(ArrayList<Student> students) {
        printSection("Students");
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.printf("%-8s %-25s %-25s %-15s %-10s%n", "ID", "Name", "Email", "Batch", "Active");
        for (Student student : students) {
            System.out.printf(
                    "%-8d %-25s %-25s %-15s %-10s%n",
                    student.getId(),
                    student.getDisplayName(),
                    student.getEmail(),
                    student.getBatch(),
                    student.isActive()
            );
        }
    }

    private static void printCourseList(ArrayList<Course> courses) {
        printSection("Courses");
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        System.out.printf("%-8s %-25s %-12s %-10s %-30s%n", "ID", "Course Name", "Duration", "Active", "Description");
        for (Course course : courses) {
            System.out.printf(
                    "%-8d %-25s %-12d %-10s %-30s%n",
                    course.getId(),
                    course.getCourseName(),
                    course.getDurationInWeeks(),
                    course.isActive(),
                    course.getDescription()
            );
        }
    }

    private static void printEnrollmentList(ArrayList<Enrollment> enrollments) {
        printSection("Enrollments");
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        System.out.printf("%-8s %-12s %-12s %-18s %-12s%n", "ID", "Student ID", "Course ID", "Enrollment Date", "Status");
        for (Enrollment enrollment : enrollments) {
            System.out.printf(
                    "%-8d %-12d %-12d %-18s %-12s%n",
                    enrollment.getId(),
                    enrollment.getStudentId(),
                    enrollment.getCourseId(),
                    enrollment.getEnrollmentDate(),
                    enrollment.getStatus()
            );
        }
    }

    private static void printSuccess(String message) {
        System.out.println("Success: " + message);
    }

    private static void printError(String message) {
        System.out.println("Error: " + message);
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }

    private static String promptForText(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine();
        InputValidator.isNotEmpty(value);
        return value.trim();
    }

    private static String promptForOptionalText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int promptForInt(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine();
        return InputValidator.parseInteger(input.trim());
    }
}
