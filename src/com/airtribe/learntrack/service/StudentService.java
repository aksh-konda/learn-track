package com.airtribe.learntrack.service;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.ArrayList;

public class StudentService {
    private StudentRepository repository = new StudentRepository();

    public Student addStudent(String firstName, String lastName, String batch) {
        return addStudent(firstName, lastName, AppConstants.EMPTY_STRING, batch);
    }

    public Student addStudent(String firstName, String lastName, String email, String batch) {
        InputValidator.isNotEmpty(firstName);
        InputValidator.isNotEmpty(lastName);
        InputValidator.isNotEmpty(batch);
        String normalizedEmail = email == null ? AppConstants.EMPTY_STRING : email.trim();

        if (!InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format. Email must contain '@' and '.'");
        }

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName.trim(), lastName.trim(), normalizedEmail, batch.trim(), true);
        repository.addStudent(student);
        return student;
    }

    public ArrayList<Student> listAllStudents() {
        return repository.getAllStudents();
    }

    public ArrayList<Student> listStudents() {
        return repository.getAllStudents();
    }

    public Student findStudentById(int studentId) {
        return repository.findById(studentId);
    }

    public void updateStudent(int studentId, String firstName, String lastName, String email, String batch) {
        InputValidator.isNotEmpty(firstName);
        InputValidator.isNotEmpty(lastName);
        InputValidator.isNotEmpty(batch);
        String normalizedEmail = email == null ? AppConstants.EMPTY_STRING : email.trim();

        if (!InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format. Email must contain '@' and '.'");
        }

        Student student = repository.findById(studentId);
        student.setFirstName(firstName.trim());
        student.setLastName(lastName.trim());
        student.setEmail(normalizedEmail);
        student.setBatch(batch.trim());
        repository.updateStudent(student);
    }

    public void deactivateStudent(int studentId) {
        Student student = repository.findById(studentId);
        student.setActive(false);
        repository.updateStudent(student);
    }

    public void removeStudent(int studentId) {
        repository.deleteStudent(studentId);
    }

    public void activateStudent(int studentId) {
        Student student = repository.findById(studentId);
        student.setActive(true);
        repository.updateStudent(student);
    }
}
