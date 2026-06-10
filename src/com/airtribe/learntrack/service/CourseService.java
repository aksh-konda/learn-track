package com.airtribe.learntrack.service;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.ArrayList;

public class CourseService {
    private CourseRepository repository = new CourseRepository();

    public Course addCourse(String courseName, int durationInWeeks) {
        return addCourse(courseName, AppConstants.EMPTY_STRING, durationInWeeks);
    }

    public Course addCourse(String courseName, String description, int durationInWeeks) {
        InputValidator.isNotEmpty(courseName);
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration in weeks must be greater than 0.");
        }
        String normalizedDescription = description == null ? AppConstants.EMPTY_STRING : description.trim();

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName.trim(), normalizedDescription, durationInWeeks, true);
        repository.addCourse(course);
        return course;
    }

    public ArrayList<Course> listAllCourses() {
        return repository.getAllCourses();
    }

    public Course findCourseById(int courseId) {
        return repository.findById(courseId);
    }

    public void updateCourse(int courseId, String courseName, String description, int durationInWeeks) {
        InputValidator.isNotEmpty(courseName);
        if (durationInWeeks <= 0) {
            throw new InvalidInputException("Duration in weeks must be greater than 0.");
        }
        String normalizedDescription = description == null ? AppConstants.EMPTY_STRING : description.trim();

        Course course = repository.findById(courseId);
        course.setCourseName(courseName.trim());
        course.setDescription(normalizedDescription);
        course.setDurationInWeeks(durationInWeeks);
        repository.updateCourse(course);
    }

    public void activateCourse(int courseId) {
        Course course = repository.findById(courseId);
        course.setActive(true);
        repository.updateCourse(course);
    }

    public void deactivateCourse(int courseId) {
        Course course = repository.findById(courseId);
        course.setActive(false);
        repository.updateCourse(course);
    }
}
