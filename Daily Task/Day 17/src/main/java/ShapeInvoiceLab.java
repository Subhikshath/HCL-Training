
import java.util.List;
import java.util.Scanner;

public class ShapeInvoiceLab {

    // 1. Calculate area using pattern matching switch
    public static double calculateArea(Shape shape) {

        return switch (shape) {

            case Circle c ->
                    Math.PI * c.radius() * c.radius();

            case Rectangle r ->
                    r.length() * r.width();

            case Triangle t ->
                    0.5 * t.base() * t.height();
        };
    }

    public static void main(String[] args) {

        // 2. Shape area calculation
        System.out.println("========== SHAPE AREA CALCULATOR ==========");

        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(10, 5);
        Shape triangle = new Triangle(8, 6);

        System.out.printf("Circle Area: %.2f%n",
                calculateArea(circle));

        System.out.printf("Rectangle Area: %.2f%n",
                calculateArea(rectangle));

        System.out.printf("Triangle Area: %.2f%n",
                calculateArea(triangle));


        // 3. Invoice email using text block
        System.out.println("\n========== INVOICE EMAIL ==========");

        String customerName = "Arun";
        int invoiceNumber = 1001;
        double amount = 2500.00;

        String invoiceEmail = """
                Dear %s,

                Thank you for your purchase!

                Invoice Number: %d
                Total Amount: Rs. %.2f

                Your payment has been received successfully.

                Regards,
                ABC Store
                """.formatted(customerName, invoiceNumber, amount);

        System.out.println(invoiceEmail);


        // 4. Demonstrate List.of() immutability
        System.out.println("========== IMMUTABLE LIST ==========");

        List<String> products =
                List.of("Laptop", "Mouse", "Keyboard");

        System.out.println("Products: " + products);

        try {

            products.add("Monitor");

        } catch (UnsupportedOperationException e) {

            System.out.println(
                    "Cannot modify List.of(): "
                            + e.getClass().getSimpleName()
            );
        }


        // 5. Clean user input using strip() and isBlank()
        System.out.println("\n========== INPUT CLEANING ==========");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");

        String input = scanner.nextLine();

        String cleanedInput = input.strip();

        if (cleanedInput.isBlank()) {

            System.out.println("Name cannot be empty!");

        } else {

            System.out.println(
                    "Welcome, " + cleanedInput + "!"
            );
        }

        scanner.close();
    }
}
