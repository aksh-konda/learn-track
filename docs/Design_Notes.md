## Design Notes

### Why ArrayList Instead of Array?

`ArrayList` was used in all repositories because it handles dynamic growth automatically. A plain array has a fixed size, so adding more items later requires manual resizing and copying. Since LearnTrack stores students, courses, and enrollments in memory and the number of records can change during runtime, `ArrayList` is a simpler and more practical choice.

### Where Static Members Are Used

Static members are used in `IdGenerator`. The counters `studentIdCounter`, `courseIdCounter`, and `enrollmentIdCounter` are static so every part of the application shares the same sequence of IDs. The static methods `getNextStudentId()`, `getNextCourseId()`, and `getNextEnrollmentId()` can be called without creating an object, which fits their role as global ID utilities.

### Where Inheritance Is Used

Inheritance is used with `Person` as the base class and `Student` as the subclass. `Student` inherits shared fields such as `id`, `firstName`, `lastName`, and `email`, which avoids duplicating that data model. This also makes overriding meaningful: `Person.getDisplayName()` returns a simple full name, while `Student.getDisplayName()` adds the batch. `Student` also demonstrates constructor overloading by supporting full, partial, and minimal object creation.
