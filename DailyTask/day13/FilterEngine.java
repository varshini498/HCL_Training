import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class FilterEngine {

    static class Product {

        private final String name;
        private final double price;
        private final String category;
        private final boolean inStock;
        public Product() {
            this("Unknown", 0.0, "General", false);
        }

        public Product(String name, double price,
                       String category, boolean inStock) {

            this.name = name;
            this.price = price;
            this.category = category;
            this.inStock = inStock;
        }

        public String getName() {
            return name;
        }

        public double getPrice() {
            return price;
        }

        public String getCategory() {
            return category;
        }

        public boolean isInStock() {
            return inStock;
        }

        @Override
        public String toString() {
            return name + " | Rs." + price
                    + " | " + category
                    + " | In Stock: " + inStock;
        }
    }

    @FunctionalInterface
    interface DiscountCalculator {
        double calculate(double price, double percentage);
    }

    public static double roundPrice(double price) {
        return Math.round(price * 100.0) / 100.0;
    }

    public static List<Product> filterProducts(
            List<Product> products,
            Predicate<Product> condition) {

        List<Product> result = new ArrayList<>();

        for (Product product : products) {
            if (condition.test(product)) {
                result.add(product);
            }
        }

        return result;
    }

    public static void main(String[] args) {

        List<Product> products = Arrays.asList(
            new Product("Mouse", 500, "Electronics", true),
            new Product("Keyboard", 800, "Electronics", true),
            new Product("Laptop", 45000, "Electronics", true),
            new Product("Notebook", 100, "Stationery", true),
            new Product("Headphones", 900, "Electronics", false),
            new Product("Pen", 50, "Stationery", false)
        );

        Consumer<Product> printProduct = System.out::println;

        System.out.println("ALL PRODUCTS");
        products.forEach(printProduct);

        double maxPrice = 1000;

        Predicate<Product> priceFilter =
            p -> p.getPrice() <= maxPrice;

        Predicate<Product> categoryFilter =
            p -> p.getCategory().equals("Electronics");

        Predicate<Product> stockFilter =
            Product::isInStock;

        Predicate<Product> combinedFilter =
            priceFilter.and(categoryFilter).and(stockFilter);

        List<Product> filteredProducts =
            filterProducts(products, combinedFilter);

        System.out.println("\nAFFORDABLE ELECTRONICS IN STOCK");
        filteredProducts.forEach(printProduct);

        Predicate<Product> orFilter =
            priceFilter.or(categoryFilter);

        System.out.println("\nAFFORDABLE OR ELECTRONIC PRODUCTS");
        filterProducts(products, orFilter)
            .forEach(printProduct);

        Predicate<Product> outOfStock =
            stockFilter.negate();

        System.out.println("\nOUT OF STOCK PRODUCTS");
        filterProducts(products, outOfStock)
            .forEach(printProduct);

        Function<Product, Double> extractPrice =
            Product::getPrice;

        Function<Double, Double> discount =
            price -> price * 0.90;

        Function<Double, Double> tax =
            price -> price * 1.18;

        Function<Double, Double> round =
            FilterEngine::roundPrice;

        Function<Product, Double> finalPrice =
            extractPrice
                .andThen(discount)
                .andThen(tax)
                .andThen(round);

        System.out.println("\nFINAL PRICE AFTER DISCOUNT AND TAX");

        filteredProducts.forEach(
            p -> System.out.println(
                p.getName() + " : Rs." + finalPrice.apply(p)
            )
        );

        Function<Double, Double> discountThenTax =
            tax.compose(discount);

        System.out.println("\nCOMPOSE EXAMPLE");
        System.out.println(
            round.apply(discountThenTax.apply(1000.0))
        );

        Supplier<Product> defaultProduct =
            Product::new;

        System.out.println("\nDEFAULT PRODUCT");
        printProduct.accept(defaultProduct.get());

        DiscountCalculator customDiscount =
            (price, percentage) ->
                price - (price * percentage / 100);

        System.out.println("\nCUSTOM DISCOUNT");
        System.out.println(
            customDiscount.calculate(1000, 20)
        );
    }
}