
import java.util.*;
import java.util.concurrent.*;

public class PriceService {

    // 1. Sequential execution
    public List<Supplier.PriceQuote> fetchSequentially(
            List<Supplier> suppliers) {

        List<Supplier.PriceQuote> results = new ArrayList<>();

        for (Supplier supplier : suppliers) {

            try {
                results.add(supplier.call());

            } catch (Exception e) {

                System.out.println(e.getMessage());

                results.add(new Supplier.PriceQuote(
                        "Failed Supplier", 0, true
                ));
            }
        }

        return results;
    }

    // 2. ExecutorService + Callable
    public List<Supplier.PriceQuote> fetchUsingExecutor(
            List<Supplier> suppliers) throws Exception {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        try {
            List<Future<Supplier.PriceQuote>> futures =
                    new ArrayList<>();

            for (Supplier supplier : suppliers) {
                futures.add(executor.submit(supplier));
            }

            List<Supplier.PriceQuote> results =
                    new ArrayList<>();

            for (Future<Supplier.PriceQuote> future : futures) {
                try {
                    results.add(future.get());

                } catch (ExecutionException e) {

                    System.out.println(e.getCause().getMessage());

                    results.add(new Supplier.PriceQuote(
                            "Failed Supplier", 0, true
                    ));
                }
            }

            return results;

        } finally {
            executor.shutdown();
        }
    }

    // 3. CompletableFuture + allOf + exceptionally
    public List<Supplier.PriceQuote> fetchUsingCompletableFuture(
            List<Supplier> suppliers) {

        List<CompletableFuture<Supplier.PriceQuote>> futures =
                new ArrayList<>();

        for (Supplier supplier : suppliers) {

            CompletableFuture<Supplier.PriceQuote> future =
                    CompletableFuture.supplyAsync(() -> {

                        try {
                            return supplier.call();

                        } catch (Exception e) {
                            throw new CompletionException(e);
                        }

                    }).exceptionally(exception -> {

                        System.out.println(
                                "Handled error: "
                                        + exception.getCause().getMessage()
                        );

                        return new Supplier.PriceQuote(
                                "Failed Supplier", 0, true
                        );
                    });

            futures.add(future);
        }

        CompletableFuture<Void> allTasks =
                CompletableFuture.allOf(
                        futures.toArray(new CompletableFuture[0])
                );

        allTasks.join();

        List<Supplier.PriceQuote> results = new ArrayList<>();

        for (CompletableFuture<Supplier.PriceQuote> future : futures) {
            results.add(future.join());
        }

        return results;
    }
}
