package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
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
                    case MenuOptions.MAIN_STUDENT_MANAGEMENT:
                        runStudentManagementMenu();
                        break;
                    case MenuOptions.MAIN_COURSE_MANAGEMENT:
                        runCourseManagementMenu();
                        break;
                    case MenuOptions.MAIN_ENROLLMENT_MANAGEMENT:
                        runEnrollmentManagementMenu();
                        break;
                    case MenuOptions.MAIN_EXIT:
                        printSuccess(AppConstants.GOODBYE_MESSAGE);
                        running = false;
                        break;
                    default:
                        printError(AppConstants.INVALID_OPTION_MESSAGE);
                }
            } catch (InvalidInputException e) {
                printError("Invalid input. " + e.getMessage());
            }
        }
    }

    private static void runStudentManagementMenu() {
        boolean inStudentMenu = true;
        while (inStudentMenu) {
            printSection(AppConstants.STUDENT_SECTION);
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
                    case MenuOptions.STUDENT_ADD:
                        addStudentFlow();
                        break;
                    case MenuOptions.STUDENT_VIEW_ALL:
                        printStudentList(studentService.listAllStudents());
                        break;
                    case MenuOptions.STUDENT_SEARCH_BY_ID:
                        printSection(AppConstants.SEARCH_STUDENT_SECTION);
                        Student student = studentService.findStudentById(promptForInt("Enter student ID: "));
                        System.out.println(student);
                        break;
                    case MenuOptions.STUDENT_UPDATE:
                        updateStudentFlow();
                        break;
                    case MenuOptions.STUDENT_DEACTIVATE:
                        studentService.deactivateStudent(promptForInt("Enter student ID to deactivate: "));
                        printSuccess("Student deactivated successfully.");
                        break;
                    case MenuOptions.STUDENT_ACTIVATE:
                        studentService.activateStudent(promptForInt("Enter student ID to activate: "));
                        printSuccess("Student activated successfully.");
                        break;
                    case MenuOptions.STUDENT_BACK:
                        inStudentMenu = false;
                        break;
                    default:
                        printError(AppConstants.INVALID_OPTION_MESSAGE);
                }
            } catch (EntityNotFoundException e) {
                printError("Entity not found. " + e.getMessage());
            } catch (InvalidInputException e) {
                printError("Invalid input. " + e.getMessage());
            } catch (NumberFormatException e) {
                printError(AppConstants.INVALID_NUMBER_MESSAGE);
            }
        }
    }

    private static void runCourseManagementMenu() {
        boolean inCourseMenu = true;
        while (inCourseMenu) {
            printSection(AppConstants.COURSE_SECTION);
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
                    case MenuOptions.COURSE_ADD:
                        addCourseFlow();
                        break;
                    case MenuOptions.COURSE_VIEW_ALL:
                        printCourseList(courseService.listAllCourses());
                        break;
                    case MenuOptions.COURSE_SEARCH_BY_ID:
                        printSection(AppConstants.SEARCH_COURSE_SECTION);
                        Course course = courseService.findCourseById(promptForInt("Enter course ID: "));
                        System.out.println(course);
                        break;
                    case MenuOptions.COURSE_UPDATE:
                        updateCourseFlow();
                        break;
                    case MenuOptions.COURSE_DEACTIVATE:
                        courseService.deactivateCourse(promptForInt("Enter course ID to deactivate: "));
                        printSuccess("Course deactivated successfully.");
                        break;
                    case MenuOptions.COURSE_ACTIVATE:
                        courseService.activateCourse(promptForInt("Enter course ID to activate: "));
                        printSuccess("Course activated successfully.");
                        break;
                    case MenuOptions.COURSE_BACK:
                        inCourseMenu = false;
                        break;
                    default:
                        printError(AppConstants.INVALID_OPTION_MESSAGE);
                }
            } catch (EntityNotFoundException e) {
                printError("Entity not found. " + e.getMessage());
            } catch (InvalidInputException e) {
                printError("Invalid input. " + e.getMessage());
            } catch (NumberFormatException e) {
                printError(AppConstants.INVALID_NUMBER_MESSAGE);
            }
        }
    }

    private static void runEnrollmentManagementMenu() {
        boolean inEnrollmentMenu = true;
        while (inEnrollmentMenu) {
            printSection(AppConstants.ENROLLMENT_SECTION);
            System.out.println("1. Enroll student");
            System.out.println("2. View enrollments by student");
            System.out.println("3. View all enrollments");
            System.out.println("4. Mark completed");
            System.out.println("5. Mark cancelled");
            System.out.println("6. Back to main menu");

            try {
                int choice = getUserChoice();
                switch (choice) {
                    case MenuOptions.ENROLLMENT_ADD:
                        enrollStudentFlow();
                        break;
                    case MenuOptions.ENROLLMENT_VIEW_BY_STUDENT:
                        int studentId = promptForInt("Enter student ID: ");
                        printEnrollmentList(enrollmentService.listEnrollmentsByStudent(studentId));
                        break;
                    case MenuOptions.ENROLLMENT_VIEW_ALL:
                        printEnrollmentList(enrollmentService.getAllEnrollments());
                        break;
                    case MenuOptions.ENROLLMENT_MARK_COMPLETED:
                        enrollmentService.markEnrollmentCompleted(promptForInt("Enter enrollment ID to mark completed: "));
                        printSuccess("Enrollment marked as completed.");
                        break;
                    case MenuOptions.ENROLLMENT_MARK_CANCELLED:
                        enrollmentService.markEnrollmentCancelled(promptForInt("Enter enrollment ID to mark cancelled: "));
                        printSuccess("Enrollment marked as cancelled.");
                        break;
                    case MenuOptions.ENROLLMENT_BACK:
                        inEnrollmentMenu = false;
                        break;
                    default:
                        printError(AppConstants.INVALID_OPTION_MESSAGE);
                }
            } catch (EntityNotFoundException e) {
                printError("Entity not found. " + e.getMessage());
            } catch (InvalidInputException e) {
                printError("Invalid input. " + e.getMessage());
            } catch (NumberFormatException e) {
                printError(AppConstants.INVALID_NUMBER_MESSAGE);
            }
        }
    }

    private static void printMainMenu() {
        printSection(AppConstants.APP_TITLE);
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
    }

    private static int getUserChoice() {
        return promptForInt("Enter your choice: ");
    }

    private static void addStudentFlow() {
        printSection(AppConstants.ADD_STUDENT_SECTION);
        Student student = studentService.addStudent(
                promptForText("First name: "),
                promptForText("Last name: "),
                promptForOptionalText("Email: "),
                promptForText("Batch: ")
        );
        printSuccess("Student added successfully with ID " + student.getId() + ".");
    }

    private static void updateStudentFlow() {
        printSection(AppConstants.UPDATE_STUDENT_SECTION);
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
        printSection(AppConstants.ADD_COURSE_SECTION);
        Course course = courseService.addCourse(
                promptForText("Course name: "),
                promptForOptionalText("Description: "),
                promptForInt("Duration in weeks: ")
        );
        printSuccess("Course added successfully with ID " + course.getId() + ".");
    }

    private static void updateCourseFlow() {
        printSection(AppConstants.UPDATE_COURSE_SECTION);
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
        printSection(AppConstants.ENROLL_STUDENT_SECTION);
        Enrollment enrollment = enrollmentService.enrollStudent(
                promptForInt("Enter student ID: "),
                promptForInt("Enter course ID: "),
                promptForText("Enter enrollment date: ")
        );
        printSuccess("Enrollment created successfully with ID " + enrollment.getId() + ".");
    }

    private static void printStudentList(ArrayList<Student> students) {
        printSection(AppConstants.STUDENTS_SECTION);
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
        printSection(AppConstants.COURSES_SECTION);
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
        printSection(AppConstants.ENROLLMENTS_SECTION);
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
        System.out.println(AppConstants.SUCCESS_PREFIX + message);
    }

    private static void printError(String message) {
        System.out.println(AppConstants.ERROR_PREFIX + message);
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println(AppConstants.SECTION_BORDER_PREFIX + title + AppConstants.SECTION_BORDER_SUFFIX);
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
