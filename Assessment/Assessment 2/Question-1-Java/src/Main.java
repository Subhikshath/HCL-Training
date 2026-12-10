
import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Main {

    // Student class
    static class Student {

        private final int studentId;
        private final String studentName;
        private final String department;
        private final int semester;

        private final double subject1;
        private final double subject2;
        private final double subject3;

        public Student(int studentId, String studentName,
                       String department, int semester,
                       double subject1, double subject2,
                       double subject3) {

            this.studentId = studentId;
            this.studentName = studentName;
            this.department = department;
            this.semester = semester;
            this.subject1 = subject1;
            this.subject2 = subject2;
            this.subject3 = subject3;
        }

        public int getStudentId() {
            return studentId;
        }

        public String getStudentName() {
            return studentName;
        }

        public String getDepartment() {
            return department;
        }

        public int getSemester() {
            return semester;
        }

        public double getTotalMarks() {
            return subject1 + subject2 + subject3;
        }

        public double getPercentage() {
            return getTotalMarks() / 3.0;
        }

        @Override
        public String toString() {
            return String.format(
                "ID: %d | Name: %-12s | Department: %-5s | Semester: %d"
                + " | Marks: %.1f, %.1f, %.1f"
                + " | Total: %.1f/300 | Percentage: %.2f%%",
                studentId, studentName, department, semester,
                subject1, subject2, subject3,
                getTotalMarks(), getPercentage()
            );
        }
    }

    public static void main(String[] args) {

        // 1. Add 10 student records.
        // List.of() creates an unmodifiable list.

        List<Student> students = List.of(

            new Student(101, "Arun", "CSE", 5, 88, 91, 84),
            new Student(102, "Bala", "ECE", 5, 72, 68, 75),
            new Student(103, "Charan", "IT", 5, 95, 89, 93),
            new Student(104, "Divya", "CSE", 5, 81, 78, 86),
            new Student(105, "Ezhil", "MECH", 5, 65, 70, 69),
            new Student(106, "Farah", "ECE", 5, 92, 88, 90),
            new Student(107, "Gokul", "IT", 5, 76, 82, 79),
            new Student(108, "Harini", "CSE", 5, 98, 96, 94),
            new Student(109, "Irfan", "MECH", 5, 73, 71, 77),
            new Student(110, "Janani", "IT", 5, 85, 87, 89)

        );

        // 2. Display all student details.

        System.out.println("\n========== ALL STUDENTS ==========");

        students.forEach(System.out::println);


        // 3. Filter students scoring more than 75%.
        // Predicate is a functional interface.

        Predicate<Student> above75 =
                student -> student.getPercentage() > 75;

        System.out.println("\n========== STUDENTS ABOVE 75% ==========");

        students.stream()
                .filter(above75)
                .forEach(System.out::println);


        // 4. Calculate average percentage.
        // mapToDouble() converts Student into double values.
        // average() calculates the average.

        double average = students.stream()
                .mapToDouble(Student::getPercentage)
                .average()
                .orElse(0.0);

        System.out.printf(
                "\nClass Average Percentage: %.2f%%\n",
                average
        );


        // 5. Identify the student with highest total marks.

        Optional<Student> topper = students.stream()
                .max(Comparator.comparingDouble(
                        Student::getTotalMarks
                ));

        System.out.println("\n========== CLASS TOPPER ==========");

        topper.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("No student records found")
        );


        // 6. Group students by department.

        Map<String, List<Student>> departmentGroups =
                students.stream()
                        .collect(Collectors.groupingBy(
                                Student::getDepartment
                        ));

        System.out.println("\n========== DEPARTMENT GROUPING ==========");

        departmentGroups.forEach((department, list) -> {

            System.out.println("\nDepartment: " + department);

            list.forEach(System.out::println);
        });


        // 7. Sort students by total marks (descending order).

        System.out.println("\n========== SORTED STUDENTS ==========");

        students.stream()
                .sorted(
                        Comparator.comparingDouble(
                                Student::getTotalMarks
                        ).reversed()
                )
                .forEach(System.out::println);


        // 8. Optional: Search for a student.

        int searchId = 999;

        Optional<Student> result = students.stream()
                .filter(student ->
                        student.getStudentId() == searchId
                )
                .findFirst();

        System.out.println("\n========== STUDENT SEARCH ==========");

        result.ifPresentOrElse(
                student -> System.out.println("Found: " + student),
                () -> System.out.println(
                        "Student ID " + searchId + " not found"
                )
        );


        // 9. Department-wise performance report.

        System.out.println(
                "\n========== DEPARTMENT PERFORMANCE REPORT =========="
        );

        departmentGroups.forEach((department, list) -> {

            double departmentAverage = list.stream()
                    .mapToDouble(Student::getPercentage)
                    .average()
                    .orElse(0.0);

            System.out.printf(
                    "%s | Students: %d | Average: %.2f%%\n",
                    department,
                    list.size(),
                    departmentAverage
            );
        });


        // 10. Asynchronous report generation using CompletableFuture.

        System.out.println(
                "\n========== ASYNCHRONOUS REPORT =========="
        );

        CompletableFuture<String> reportFuture =
                CompletableFuture.supplyAsync(() -> {

                    StringBuilder report = new StringBuilder();

                    report.append(
                            "ASYNC DEPARTMENT PERFORMANCE REPORT\n"
                    );

                    departmentGroups.entrySet().stream()
                            .sorted(Map.Entry.comparingByKey())
                            .forEach(entry -> {

                                String department = entry.getKey();

                                List<Student> list = entry.getValue();

                                double avg = list.stream()
                                        .mapToDouble(Student::getPercentage)
                                        .average()
                                        .orElse(0.0);

                                Optional<Student> departmentTopper =
                                        list.stream()
                                                .max(Comparator.comparingDouble(
                                                        Student::getTotalMarks
                                                ));

                                report.append(
                                        "\nDepartment: " + department
                                );

                                report.append(
                                        "\nStudent Count: " + list.size()
                                );

                                report.append(
                                        String.format(
                                                "\nAverage: %.2f%%",
                                                avg
                                        )
                                );

                                departmentTopper.ifPresent(student ->
                                        report.append(
                                                "\nTopper: "
                                                + student.getStudentName()
                                        )
                                );

                                report.append("\n");
                            });

                    return report.toString();
                });

        try {

            // Wait for asynchronous report to finish.

            String finalReport = reportFuture.get();

            System.out.println(finalReport);

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

            System.out.println("Report generation interrupted.");

        } catch (ExecutionException e) {

            System.out.println(
                    "Report generation failed: " + e.getCause()
            );
        }

        System.out.println("\n========== PROGRAM COMPLETED ==========");
    }
}
