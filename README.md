# LearnTrack

LearnTrack is a console-based Core Java application for managing students, courses, and enrollments. It uses in-memory `ArrayList` storage and a menu-driven interface to perform CRUD-style operations with validation and exception-based error handling.

## Compile

```bash
javac -d bin $(find src -name "*.java")
```

## Run

```bash
java -cp bin com.airtribe.learntrack.Main
```

## Features

- Add, list, search, update, activate, and deactivate students
- Add, list, search, update, activate, and deactivate courses
- Create enrollments and update enrollment status
- Input validation for required fields, numbers, email format, and course duration
- Custom exceptions for invalid input and missing entities
- Auto-generated IDs through static utility methods

## Project Structure

- `entity`: domain models such as `Person`, `Student`, `Course`, and `Enrollment`
- `service`: business logic for students, courses, and enrollments
- `repository`: in-memory storage using `ArrayList`
- `util`: helpers such as `InputValidator` and `IdGenerator`
- `exception`: custom runtime exceptions
- `enums`: status enums used in the application
