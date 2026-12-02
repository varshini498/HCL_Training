import java.util.*;
import java.util.stream.*;

public class SalesAnalytics {

    record Order(
            int orderId,
            String customer,
            String category,
            String product,
            int quantity,
            double price,
            String status
    ) {
        public double revenue() {
            return quantity * price;
        }
    }

    public static List<Order> generateOrders() {

        String[] customers = {
            "Arun", "Priya", "Divya",
            "Karthik", "Meena"
        };

        String[] categories = {
            "Electronics", "Clothing", "Books"
        };

        String[] products = {
            "Mouse", "T-Shirt", "Java Book",
            "Keyboard", "Jeans", "Python Book"
        };

        double[] prices = {
            500, 400, 300, 800, 1000, 600
        };

        return IntStream.rangeClosed(1, 1000)
                .mapToObj(i -> {

                    int index = (i - 1) % products.length;

                    return new Order(
                            i,
                            customers[(i - 1) % customers.length],
                            categories[index % categories.length],
                            products[index],
                            (i % 5) + 1,
                            prices[index],
                            i % 4 == 0
                                    ? "PENDING"
                                    : "COMPLETED"
                    );
                })
                .toList();
    }


    public static long heavyCalculation(int number) {

        long result = 0;

        for (int i = 1; i <= 100000; i++) {
            result += (long) number * i % 97;
        }

        return result;
    }

    public static void main(String[] args) {

        List<Order> orders = generateOrders();

        System.out.println("===== SALES ANALYTICS =====");
        System.out.println("Total Orders: " + orders.size());

        Map<String, Double> revenueByCategory =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::category,
                                TreeMap::new,
                                Collectors.summingDouble(Order::revenue)
                        ));

        System.out.println("\n1. REVENUE BY CATEGORY");
        revenueByCategory.forEach((category, revenue) ->
                System.out.printf("%s: %.2f%n", category, revenue));

        Map<String, Double> customerRevenue =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                Order::customer,
                                Collectors.summingDouble(Order::revenue)
                        ));

        List<Map.Entry<String, Double>> topCustomers =
                customerRevenue.entrySet()
                        .stream()
                        .sorted(Map.Entry
                                .<String, Double>comparingByValue()
                                .reversed()
                                .thenComparing(Map.Entry::getKey))
                        .limit(3)
                        .collect(Collectors.toList());

        System.out.println("\n2. TOP 3 CUSTOMERS");

        topCustomers.forEach(entry ->
                System.out.printf("%s: %.2f%n",
                        entry.getKey(), entry.getValue()));

        Map<Boolean, List<Order>> partitionedOrders =
                orders.stream()
                        .collect(Collectors.partitioningBy(
                                order -> order.status()
                                        .equals("COMPLETED")
                        ));

        System.out.println("\n3. ORDER STATUS");

        System.out.println("Completed Orders: "
                + partitionedOrders.get(true).size());

        System.out.println("Pending Orders: "
                + partitionedOrders.get(false).size());

        double averageBasketSize =
                orders.stream()
                        .collect(Collectors.averagingInt(
                                Order::quantity
                        ));

        System.out.println("\n4. AVERAGE BASKET SIZE");

        System.out.printf("%.2f items per order%n",
                averageBasketSize);

        String productList =
                orders.stream()
                        .map(Order::product)
                        .distinct()
                        .sorted()
                        .collect(Collectors.joining(", "));

        System.out.println("\n5. PRODUCT LIST");
        System.out.println(productList);

        Map<Integer, Double> orderRevenue =
                orders.stream()
                        .collect(Collectors.toMap(
                                Order::orderId,
                                Order::revenue
                        ));

        System.out.println("\n6. ORDER REVENUE LOOKUP");
        System.out.println("Order 1 Revenue: "
                + orderRevenue.get(1));

       
        DoubleSummaryStatistics statistics =
                orders.stream()
                        .collect(Collectors.summarizingDouble(
                                Order::revenue
                        ));

        System.out.println("\n7. SALES STATISTICS");

        System.out.printf("Total Revenue: %.2f%n",
                statistics.getSum());

        System.out.printf("Minimum Order Revenue: %.2f%n",
                statistics.getMin());

        System.out.printf("Maximum Order Revenue: %.2f%n",
                statistics.getMax());

        System.out.printf("Average Order Revenue: %.2f%n",
                statistics.getAverage());

       
        long completedCount = orders.stream()
                .filter(order -> order.status().equals("COMPLETED"))
                .count();

        boolean hasPending = orders.stream()
                .anyMatch(order -> order.status().equals("PENDING"));

        double totalRevenue = orders.stream()
                .map(Order::revenue)
                .reduce(0.0, Double::sum);

        System.out.println("\n8. ADDITIONAL STREAM OPERATIONS");
        System.out.println("Completed Count: " + completedCount);
        System.out.println("Has Pending Orders: " + hasPending);
        System.out.println("Total Revenue using reduce: "
                + totalRevenue);

       
        List<List<String>> groupedProducts = List.of(
                List.of("Mouse", "Keyboard"),
                List.of("T-Shirt", "Jeans"),
                List.of("Java Book", "Python Book")
        );

        List<String> flattenedProducts =
                groupedProducts.stream()
                        .flatMap(List::stream)
                        .collect(Collectors.toList());

        System.out.println("\n9. FLATTENED PRODUCT LIST");
        System.out.println(flattenedProducts);

        List<Integer> numbers =
                IntStream.rangeClosed(1, 1000)
                        .boxed()
                        .toList();

        numbers.stream()
                .mapToLong(SalesAnalytics::heavyCalculation)
                .sum();

        numbers.parallelStream()
                .mapToLong(SalesAnalytics::heavyCalculation)
                .sum();

        long start = System.nanoTime();

        long sequentialResult = numbers.stream()
                .mapToLong(SalesAnalytics::heavyCalculation)
                .sum();

        double sequentialTime =
                (System.nanoTime() - start) / 1_000_000.0;

        start = System.nanoTime();

        long parallelResult = numbers.parallelStream()
                .mapToLong(SalesAnalytics::heavyCalculation)
                .sum();

        double parallelTime =
                (System.nanoTime() - start) / 1_000_000.0;

        System.out.println("\n10. PERFORMANCE COMPARISON");

        System.out.printf("Sequential Time: %.2f ms%n",
                sequentialTime);

        System.out.printf("Parallel Time: %.2f ms%n",
                parallelTime);

        System.out.println("Results Match: "
                + (sequentialResult == parallelResult));
    }
}