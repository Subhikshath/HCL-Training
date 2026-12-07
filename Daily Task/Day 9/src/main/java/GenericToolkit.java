
import java.util.*;
import java.io.*;

public class GenericToolkit {

    // 1. Generic Pair class
    static class Pair<K, V> {
        K first;
        V second;

        Pair(K first, V second) {
            this.first = first;
            this.second = second;
        }

        void display() {
            System.out.println(first + " : " + second);
        }
    }

    // 2. Bounded generic Box class
    static class Box<T extends Number> {
        T value;

        Box(T value) {
            this.value = value;
        }

        void display() {
            System.out.println("Box value: " + value);
        }

        double getDoubleValue() {
            return value.doubleValue();
        }
    }

    // 3. Generic max method
    static <T extends Comparable<T>> T max(T a, T b) {
        if (a.compareTo(b) > 0) {
            return a;
        }
        return b;
    }

    // 4. Wildcard methods

    // Accepts any type
    static void printList(List<?> list) {
        System.out.println(list);
    }

    // Reads Number and its subclasses
    static double calculateSum(List<? extends Number> list) {
        double sum = 0;

        for (Number number : list) {
            sum += number.doubleValue();
        }

        return sum;
    }

    // Accepts Integer and its parent types
    static void addNumbers(List<? super Integer> list) {
        list.add(10);
        list.add(20);
    }

    // 6. Custom AutoCloseable resources
    static class MyResource implements AutoCloseable {
        String name;

        MyResource(String name) {
            this.name = name;
            System.out.println(name + " opened");
        }

        public void close() {
            System.out.println(name + " closed");
        }
    }

    public static void main(String[] args) {

        // Pair demonstration
        System.out.println("1. Pair:");

        Pair<Integer, String> pair =
                new Pair<>(101, "Laptop");

        pair.display();

        // Box demonstration
        System.out.println("\n2. Box:");

        Box<Integer> box = new Box<>(500);

        box.display();

        System.out.println("Double value: " +
                box.getDoubleValue());

        // Max demonstration
        System.out.println("\n3. Maximum:");

        System.out.println("Maximum integer: " +
                max(20, 50));

        System.out.println("Maximum string: " +
                max("Apple", "Orange"));

        // Wildcard demonstration
        System.out.println("\n4. Wildcards:");

        List<String> names =
                Arrays.asList("Arun", "Bala", "Charan");

        printList(names);

        List<Integer> numbers =
                Arrays.asList(10, 20, 30);

        System.out.println("Sum: " +
                calculateSum(numbers));

        List<Number> values = new ArrayList<>();

        addNumbers(values);

        System.out.println("Added values: " + values);

        // 5. Read CSV using try-with-resources
        System.out.println("\n5. Reading products.csv:");

        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader("products.csv"))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }

        // 6. AutoCloseable closing order
        System.out.println("\n6. Resource closing order:");

        try (MyResource first = new MyResource("Resource A");
             MyResource second = new MyResource("Resource B");
             MyResource third = new MyResource("Resource C")) {

            System.out.println("Inside try block");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
