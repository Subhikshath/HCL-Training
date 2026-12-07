package org.example;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StudentManagement2 {

    public record Student(int id, String name, double marks) {
    }

    public static String gradeFromMarks(double marks) {
        int bucket = (int) Math.floor(marks / 10.0);
        return switch (bucket) {
            case 10, 9 -> "A+";
            case 8 -> "A";
            case 7 -> "B";
            case 6 -> "C";
            case 5 -> "D";
            default -> "F";
        };
    }

    public static Optional<Student> findStudentById(List<Student> students, int targetId) {
        return students.stream()
                .filter(student -> student.id() == targetId)
                .findFirst();
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student(101, "Aarav", 85.5),
                new Student(102, "Diya", 42.0),
                new Student(103, "Karthik", 74.0),
                new Student(104, "Meera", 50.0),
                new Student(105, "Rohan", 38.5),
                new Student(106, "Ananya", 91.0),
                new Student(107, "Vikram", 49.5),
                new Student(108, "Sneha", 63.0),
                new Student(109, "Arjun", 55.5),
                new Student(110, "Kavya", 29.0)
        );

        double passThreshold = 50.0;

        long passedCount = students.stream()
                .filter(student -> student.marks() >= passThreshold)
                .count();

        double highestMark = students.stream()
                .mapToDouble(Student::marks)
                .max()
                .orElse(0.0);

        double averageMark = students.stream()
                .mapToDouble(Student::marks)
                .average()
                .orElse(0.0);

        String foundStudentLine = findStudentById(students, 106)
                .map(s -> "%s (ID %d) - %.1f [%s]".formatted(s.name(), s.id(), s.marks(), gradeFromMarks(s.marks())))
                .orElse("Student not found");

        String missingStudentLine = findStudentById(students, 999)
                .map(s -> "%s (ID %d) - %.1f [%s]".formatted(s.name(), s.id(), s.marks(), gradeFromMarks(s.marks())))
                .orElse("No student found with ID 999");

        String report = """
                ========================================
                STUDENT MANAGEMENT REPORT (ASSIGNMENT 2)
                ========================================
                Total Students : %d
                Passed (>= %.1f): %d
                Highest Mark   : %.1f
                Average Mark   : %.2f

                Optional Lookup Results:
                - Search ID 106: %s
                - Search ID 999: %s
                ========================================
                """.formatted(
                students.size(),
                passThreshold,
                passedCount,
                highestMark,
                averageMark,
                foundStudentLine,
                missingStudentLine
        );

        System.out.println(report);
    }
}