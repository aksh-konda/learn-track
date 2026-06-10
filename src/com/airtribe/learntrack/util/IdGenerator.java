package com.airtribe.learntrack.util;

import com.airtribe.learntrack.constants.AppConstants;

public class IdGenerator {
    private static int studentIdCounter = AppConstants.INITIAL_STUDENT_ID;
    private static int courseIdCounter = AppConstants.INITIAL_COURSE_ID;
    private static int enrollmentIdCounter = AppConstants.INITIAL_ENROLLMENT_ID;

    public static int getNextStudentId() {
        return ++studentIdCounter;
    }

    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }
}
