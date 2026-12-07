
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ProductFilterEngine {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product(101, "Laptop", "Electronics", 55000, true));
        products.add(new Product(102, "Mouse", "Electronics", 800, true));
        products.add(new Product(103, "Keyboard", "Electronics", 1500, false));
        products.add(new Product(104, "Phone", "Electronics", 25000, true));
        products.add(new Product(105, "Chair", "Furniture", 3000, true));
        products.add(new Product(106, "Monitor", "Electronics", 12000, true));

        // Supplier: Create a default product
        Supplier<Product> defaultProductSupplier =
                ProductFilterEngine::createDefaultProduct;

        products.add(defaultProductSupplier.get());

        // Predicate: Define filtering conditions
        double maxPrice = 30000;
        String selectedCategory = "Electronics";

        Predicate<Product> priceFilter =
                product -> product.getPrice() <= maxPrice;

        Predicate<Product> categoryFilter =
                product -> product.getCategory()
                        .equalsIgnoreCase(selectedCategory);

        Predicate<Product> stockFilter = Product::isInStock;

        // Combine predicates
        Predicate<Product> combinedFilter =
                priceFilter.and(categoryFilter).and(stockFilter);

        // Consumer: Print products
        Consumer<Product> printProduct = System.out::println;

        System.out.println("ALL PRODUCTS:");
        products.forEach(printProduct);

        System.out.println("\nFILTERED PRODUCTS:");

        products.stream()
                .filter(combinedFilter)
                .forEach(printProduct);

        // Function: Transform product names
        Function<Product, String> getProductName = Product::getName;
        Function<String, String> convertToUpperCase = String::toUpperCase;

        Function<Product, String> nameFormatter =
                getProductName.andThen(convertToUpperCase);

        System.out.println("\nTRANSFORMED PRODUCT NAMES:");

        products.stream()
                .map(nameFormatter)
                .forEach(System.out::println);
    }

    // Supplier factory method
    public static Product createDefaultProduct() {
        return new Product(
                107, "Headphones", "Electronics", 2000, true
        );
    }
}
