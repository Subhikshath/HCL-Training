
import java.util.*;
import java.util.stream.Collectors;

public class SalesAnalytics {

    public static void main(String[] args) {

        List<Order> orders = generateOrders();

        System.out.println("TOTAL ORDERS: " + orders.size());

        // 1. Revenue by category
        Map<String, Double> revenueByCategory =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::getCategory,
                                Collectors.summingDouble(Order::getRevenue)
                        ));

        System.out.println("\nREVENUE BY CATEGORY:");

        revenueByCategory.forEach((category, revenue) ->
                System.out.println(category + " : Rs." + revenue)
        );

        // 2. Top 3 customers by total revenue
        Map<String, Double> customerRevenue =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::getCustomerName,
                                Collectors.summingDouble(Order::getRevenue)
                        ));

        System.out.println("\nTOP 3 CUSTOMERS:");

        customerRevenue.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Double>comparingByValue()
                        .reversed())
                .limit(3)
                .forEach(entry ->
                        System.out.println(entry.getKey()
                                + " : Rs." + entry.getValue())
                );

        // 3. Partition orders by status
        Map<Boolean, List<Order>> partitionedOrders =
                orders.stream()
                        .collect(Collectors.partitioningBy(
                                order -> order.getStatus().equals("COMPLETED")
                        ));

        System.out.println("\nCOMPLETED ORDERS: "
                + partitionedOrders.get(true).size());

        System.out.println("PENDING / CANCELLED ORDERS: "
                + partitionedOrders.get(false).size());

        // 4. Average basket size
        double averageBasketSize =
                orders.stream()
                        .collect(Collectors.averagingInt(Order::getQuantity));

        System.out.println("\nAVERAGE BASKET SIZE: "
                + averageBasketSize);

        // 5. Comma-joined product list
        String productList =
                orders.stream()
                        .map(Order::getProductName)
                        .distinct()
                        .collect(Collectors.joining(", "));

        System.out.println("\nPRODUCT LIST:");
        System.out.println(productList);

        // 6. Sequential vs Parallel CPU-heavy map
        System.out.println("\nSEQUENTIAL VS PARALLEL PERFORMANCE:");

        long sequentialStart = System.nanoTime();

        long sequentialResult =
                orders.stream()
                        .mapToLong(SalesAnalytics::cpuHeavyCalculation)
                        .sum();

        long sequentialEnd = System.nanoTime();

        long parallelStart = System.nanoTime();

        long parallelResult =
                orders.parallelStream()
                        .mapToLong(SalesAnalytics::cpuHeavyCalculation)
                        .sum();

        long parallelEnd = System.nanoTime();

        System.out.println("Sequential time: "
                + (sequentialEnd - sequentialStart) / 1_000_000
                + " ms");

        System.out.println("Parallel time: "
                + (parallelEnd - parallelStart) / 1_000_000
                + " ms");

        System.out.println("Sequential result: " + sequentialResult);
        System.out.println("Parallel result: " + parallelResult);
    }

    // Generate 1,000 sample orders
    public static List<Order> generateOrders() {

        List<Order> orders = new ArrayList<>();

        String[] customers = {
                "Arun", "Bala", "Charan", "David", "Ezhil",
                "Farhan", "Gokul", "Hari", "Karthik", "Manoj"
        };

        String[] categories = {
                "Electronics", "Clothing", "Furniture", "Books"
        };

        String[] products = {
                "Laptop", "Shirt", "Chair", "Java Book",
                "Phone", "Jeans", "Table", "Python Book"
        };

        String[] statuses = {
                "COMPLETED", "PENDING", "CANCELLED"
        };

        Random random = new Random(42);

        for (int i = 1; i <= 1000; i++) {

            String customer =
                    customers[random.nextInt(customers.length)];

            String category =
                    categories[random.nextInt(categories.length)];

            String product =
                    products[random.nextInt(products.length)];

            int quantity = random.nextInt(5) + 1;

            double price = random.nextInt(5000) + 500;

            String status =
                    statuses[random.nextInt(statuses.length)];

            orders.add(new Order(
                    i, customer, category,
                    product, quantity, price, status
            ));
        }

        return orders;
    }

    // CPU-heavy calculation for performance comparison
    public static long cpuHeavyCalculation(Order order) {

        long result = 0;

        for (int i = 1; i <= 10000; i++) {
            result += (long) i * i;
        }

        return result + (long) order.getRevenue();
    }
}
