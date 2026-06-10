package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;

public class EnrollmentRepository {
    private static ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void addEnrollment(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public Enrollment findById(int id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + id + " not found.");
    }

    public ArrayList<Enrollment> getAllEnrollments() {
        return new ArrayList<>(enrollments);
    }

    public ArrayList<Enrollment> getByStudentId(int studentId) {
        ArrayList<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    public ArrayList<Enrollment> getByStudentAndCourse(int studentId, int courseId) {
        ArrayList<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId && enrollment.getCourseId() == courseId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    public void updateEnrollment(Enrollment enrollment) {
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getId() == enrollment.getId()) {
                enrollments.set(i, enrollment);
                return;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + enrollment.getId() + " not found.");
    }

    public void deleteEnrollment(int id) {
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getId() == id) {
                enrollments.remove(i);
                return;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + id + " not found.");
    }

    public boolean exists(int id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return true;
            }
        }
        return false;
    }
}
