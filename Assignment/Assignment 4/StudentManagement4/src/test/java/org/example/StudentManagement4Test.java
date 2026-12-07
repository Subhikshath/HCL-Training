package org.example;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StudentManagement4Test {
    @Test
    void countsStudentsAtOrAbovePassMark() {
        List<StudentManagement4.Student> students = List.of(
                new StudentManagement4.Student(201, "Aarav", 50.0),
                new StudentManagement4.Student(202, "Diya", 76.5),
                new StudentManagement4.Student(203, "Karthik", 42.0)
        );

        assertEquals(2, StudentManagement4.countPassedStudents(students));
    }
}