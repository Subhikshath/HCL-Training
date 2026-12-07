package org.example;

import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class StudentManagement1 {

    public record Student(int id, String name, double marks) {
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

        Predicate<Student> scoredFiftyOrAbove = student -> student.marks() >= 50.0;

        Function<Student, String> toDisplayString = student ->
                String.format("ID: %d | Name: %s | Marks: %.1f",
                        student.id(), student.name(), student.marks());

        Consumer<String> printResult = System.out::println;

        System.out.println("Students scoring 50 or above:");
        students.stream()
                .filter(scoredFiftyOrAbove)
                .map(toDisplayString)
                .forEach(printResult);
    }
}