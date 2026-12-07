package org.example;

import java.util.List;

public class StudentManagement4 {
    private static final double PASS_MARK = 50.0;

    public record Student(int id, String name, double marks) {
    }

    public static long countPassedStudents(List<Student> students) {
        long passedCount = 0;
        for (Student student : students) {
            if (student.marks() >= PASS_MARK) {
                passedCount++;
            }
        }
        return passedCount;
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(201, "Aarav", 50.0),
                new Student(202, "Diya", 76.5),
                new Student(203, "Karthik", 42.0)
        );

        System.out.printf("Students passed (minimum %.1f): %d%n",
                PASS_MARK, countPassedStudents(students));
    }
}