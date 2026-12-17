import java.util.*;
import java.util.stream.*;

public class StreamPipelineLab {
    record Student(String name, int score, boolean active) {}
    record Sale(String category, int amount) {}
    record Book(String title) {}

    public static List<String> topActiveStudentNames(List<Student> students) {
        return students.stream()
                .filter(Student::active)
                .filter(student -> student.score() >= 80)
                .sorted(Comparator.comparingInt(Student::score).reversed())
                .map(Student::name)
                .toList();
    }

    public static Map<String, Integer> totalSalesByCategory(List<Sale> sales) {
        return sales.stream()
                .collect(Collectors.groupingBy(
                        Sale::category,
                        Collectors.summingInt(Sale::amount)));
    }

    public static Optional<String> longestJavaTitle(List<Book> books) {
        return books.stream()
                .filter(book -> book.title().toLowerCase(Locale.ROOT).contains("java"))
                .sorted(Comparator.comparingInt((Book book) -> book.title().length()).reversed())
                .map(Book::title)
                .findFirst();
    }

    public static void main(String[] args) {
        List<Student> students = List.of(
                new Student("Asha", 92, true),
                new Student("Bala", 80, true),
                new Student("Charan", 70, true),
                new Student("Deepa", 95, false));

        List<String> expectedNames = List.of("Asha", "Bala");
        List<String> actualNames = topActiveStudentNames(students);
        if (!expectedNames.equals(actualNames)) throw new AssertionError("Student pipeline failed");

        Map<String, Integer> sales = totalSalesByCategory(List.of(
                new Sale("Books", 300),
                new Sale("Electronics", 700),
                new Sale("Books", 200)));
        if (!sales.equals(Map.of("Books", 500, "Electronics", 700)))
            throw new AssertionError("Sales pipeline failed");

        Optional<String> title = longestJavaTitle(List.of(
                new Book("Java Basics"),
                new Book("Advanced Java Streams"),
                new Book("Python Guide")));
        if (!title.orElse("").equals("Advanced Java Streams"))
            throw new AssertionError("Title pipeline failed");

        System.out.println("All three stream pipelines passed known-answer tests.");
    }
}
