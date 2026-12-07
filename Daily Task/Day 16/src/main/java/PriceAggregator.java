
import java.util.*;

public class PriceAggregator {

    public static void main(String[] args) throws Exception {

        PriceService service = new PriceService();

        // Three suppliers
        List<Supplier> suppliers = Arrays.asList(

                new Supplier("Supplier A", 50000, 1500, false),

                new Supplier("Supplier B", 48000, 1200, false),

                new Supplier("Supplier C", 52000, 1800, false)
        );

        // 1. Sequential Execution
        System.out.println(
                "\n========== SEQUENTIAL EXECUTION =========="
        );

        long start = System.currentTimeMillis();

        List<Supplier.PriceQuote> sequentialResults =
                service.fetchSequentially(suppliers);

        long sequentialTime =
                System.currentTimeMillis() - start;

        displayResults(sequentialResults);

        System.out.println("Sequential Time: "
                + sequentialTime + " ms");


        // 2. ExecutorService
        System.out.println(
                "\n========== EXECUTOR SERVICE =========="
        );

        start = System.currentTimeMillis();

        List<Supplier.PriceQuote> executorResults =
                service.fetchUsingExecutor(suppliers);

        long executorTime =
                System.currentTimeMillis() - start;

        displayResults(executorResults);

        System.out.println("ExecutorService Time: "
                + executorTime + " ms");


        // 3. CompletableFuture
        System.out.println(
                "\n========== COMPLETABLE FUTURE =========="
        );

        // Supplier C will fail in this approach
        List<Supplier> futureSuppliers = Arrays.asList(

                new Supplier("Supplier A", 50000, 1500, false),

                new Supplier("Supplier B", 48000, 1200, false),

                new Supplier("Supplier C", 52000, 1800, true)
        );

        start = System.currentTimeMillis();

        List<Supplier.PriceQuote> futureResults =
                service.fetchUsingCompletableFuture(futureSuppliers);

        long futureTime =
                System.currentTimeMillis() - start;

        displayResults(futureResults);

        System.out.println("CompletableFuture Time: "
                + futureTime + " ms");


        // 4. Find lowest price
        System.out.println(
                "\n========== PRICE COMPARISON =========="
        );

        findLowestPrice(futureResults);


        // 5. Compare execution times
        System.out.println(
                "\n========== EXECUTION TIME COMPARISON =========="
        );

        System.out.println("Sequential: "
                + sequentialTime + " ms");

        System.out.println("ExecutorService: "
                + executorTime + " ms");

        System.out.println("CompletableFuture: "
                + futureTime + " ms");
    }


    // Display supplier results
    public static void displayResults(
            List<Supplier.PriceQuote> results) {

        for (Supplier.PriceQuote quote : results) {

            if (quote.isFailed()) {

                System.out.println(
                        quote.getSupplierName() + ": Failed"
                );

            } else {

                System.out.println(
                        quote.getSupplierName()
                                + ": ₹" + quote.getPrice()
                );
            }
        }
    }


    // Find the lowest available price
    public static void findLowestPrice(
            List<Supplier.PriceQuote> results) {

        Supplier.PriceQuote lowest = null;

        for (Supplier.PriceQuote quote : results) {

            if (!quote.isFailed()) {

                if (lowest == null ||
                        quote.getPrice() < lowest.getPrice()) {

                    lowest = quote;
                }
            }
        }

        if (lowest != null) {

            System.out.println(
                    "Lowest Price: "
                            + lowest.getSupplierName()
                            + " - ₹" + lowest.getPrice()
            );

        } else {

            System.out.println("No prices available");
        }
    }
}
