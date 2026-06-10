package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.ArrayList;

public class EnrollmentService {
    private EnrollmentRepository enrollmentRepository = new EnrollmentRepository();
    private StudentService studentService = new StudentService();
    private CourseService courseService = new CourseService();

    public Enrollment enrollStudent(int studentId, int courseId, String enrollmentDate) {
        InputValidator.isNotEmpty(enrollmentDate);
        String normalizedEnrollmentDate = enrollmentDate.trim();

        // Validate student exists
        Student student = studentService.findStudentById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Cannot enroll inactive student.");
        }

        // Validate course exists
        Course course = courseService.findCourseById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Cannot enroll in inactive course.");
        }

        // Check if already enrolled
        ArrayList<Enrollment> existing = enrollmentRepository.getByStudentAndCourse(studentId, courseId);
        if (existing.size() > 0) {
            throw new InvalidInputException("Student is already enrolled in this course.");
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId, normalizedEnrollmentDate, EnrollmentStatus.ACTIVE);
        enrollmentRepository.addEnrollment(enrollment);
        return enrollment;
    }

    public ArrayList<Enrollment> listEnrollmentsByStudent(int studentId) {
        return enrollmentRepository.getByStudentId(studentId);
    }

    public ArrayList<Enrollment> getAllEnrollments() {
        return enrollmentRepository.getAllEnrollments();
    }

    public Enrollment findEnrollmentById(int enrollmentId) {
        return enrollmentRepository.findById(enrollmentId);
    }

    public void markEnrollmentCompleted(int enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
        enrollmentRepository.updateEnrollment(enrollment);
    }

    public void markEnrollmentCancelled(int enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        enrollmentRepository.updateEnrollment(enrollment);
    }
}
