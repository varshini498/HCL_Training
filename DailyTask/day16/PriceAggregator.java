
import java.util.List;
import java.util.Comparator;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.*;

public class PriceAggregator {

    record Price(String supplier, double amount) {}

    public static Price fetchPrice(
            String supplier,
            double amount,
            long delay,
            boolean shouldFail) {

        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    supplier + " was interrupted", e);
        }

        if (shouldFail) {
            throw new IllegalStateException(
                    supplier + " is unavailable");
        }

        return new Price(supplier, amount);
    }

    public static void displayPrices(List<Price> prices) {

        prices.forEach(price ->
                System.out.printf(Locale.US,
                        "%s: Rs. %.2f%n",
                        price.supplier(),
                        price.amount()));

        prices.stream()
                .min(Comparator.comparingDouble(Price::amount))
                .ifPresentOrElse(
                        price -> System.out.printf(Locale.US,
                                "Best Price: %s - Rs. %.2f%n",
                                price.supplier(),
                                price.amount()),
                        () -> System.out.println(
                                "No suppliers available"));
    }

    
    public static double elapsedTime(long start) {
        return (System.nanoTime() - start) / 1_000_000.0;
    }

    public static double sequentialExecution() {

        System.out.println("\n1. SEQUENTIAL EXECUTION");

        long start = System.nanoTime();

        Price a = fetchPrice(
                "Supplier A", 1200, 1000, false);

        Price b = fetchPrice(
                "Supplier B", 950, 2000, false);

        Price c = fetchPrice(
                "Supplier C", 1100, 1500, false);

        double time = elapsedTime(start);

        displayPrices(List.of(a, b, c));

        System.out.printf(Locale.US,
                "Execution Time: %.2f ms%n", time);

        return time;
    }

    public static double executorExecution(
            ExecutorService executor)
            throws InterruptedException, ExecutionException {

        System.out.println(
                "\n2. EXECUTOR SERVICE EXECUTION");

        long start = System.nanoTime();

        Callable<Price> taskA = () ->
                fetchPrice("Supplier A", 1200, 1000, false);

        Callable<Price> taskB = () ->
                fetchPrice("Supplier B", 950, 2000, false);

        Callable<Price> taskC = () ->
                fetchPrice("Supplier C", 1100, 1500, false);

        Future<Price> futureA = executor.submit(taskA);
        Future<Price> futureB = executor.submit(taskB);
        Future<Price> futureC = executor.submit(taskC);

        List<Price> prices = List.of(
                futureA.get(),
                futureB.get(),
                futureC.get());

        double time = elapsedTime(start);

        displayPrices(prices);

        System.out.printf(Locale.US,
                "Execution Time: %.2f ms%n", time);

        return time;
    }

    public static double completableFutureExecution(
            ExecutorService executor) {

        System.out.println(
                "\n3. COMPLETABLE FUTURE EXECUTION");

        long start = System.nanoTime();

        CompletableFuture<Price> futureA =
                CompletableFuture.supplyAsync(() ->
                        fetchPrice("Supplier A",
                                1200, 1000, false), executor);

        CompletableFuture<Price> futureB =
                CompletableFuture.supplyAsync(() ->
                        fetchPrice("Supplier B",
                                950, 2000, false), executor);

        CompletableFuture<Price> futureC =
                CompletableFuture.supplyAsync(() ->
                        fetchPrice("Supplier C",
                                1100, 1500, false), executor);

        CompletableFuture.allOf(
                futureA, futureB, futureC).join();

        List<Price> prices = List.of(
                futureA.join(),
                futureB.join(),
                futureC.join());

        double time = elapsedTime(start);

        displayPrices(prices);

        System.out.printf(Locale.US,
                "Execution Time: %.2f ms%n", time);

        double discountedPrice = futureB
                .thenApply(price -> price.amount() * 0.90)
                .join();

        System.out.printf(Locale.US,
                "Supplier B after 10%% discount: Rs. %.2f%n",
                discountedPrice);

        double combinedPrice = futureA
                .thenCombine(futureB,
                        (a, b) -> a.amount() + b.amount())
                .join();

        System.out.printf(Locale.US,
                "Combined Price of A and B: Rs. %.2f%n",
                combinedPrice);

        return time;
    }

    public static CompletableFuture<Optional<Price>>
            safeFetch(String supplier,
                      double amount,
                      long delay,
                      boolean shouldFail,
                      ExecutorService executor) {

        return CompletableFuture.supplyAsync(() ->
                        fetchPrice(supplier, amount,
                                delay, shouldFail), executor)

                .thenApply(Optional::of)

                .exceptionally(error -> {
                    System.out.println(
                            supplier + " failed. Skipping supplier.");
                    return Optional.empty();
                });
    }

    public static void failureHandling(
            ExecutorService executor) {

        System.out.println("\n4. SUPPLIER FAILURE HANDLING");

        CompletableFuture<Optional<Price>> futureA =
                safeFetch("Supplier A",
                        1200, 1000, false, executor);

        CompletableFuture<Optional<Price>> futureB =
                safeFetch("Supplier B",
                        950, 2000, true, executor);

        CompletableFuture<Optional<Price>> futureC =
                safeFetch("Supplier C",
                        1100, 1500, false, executor);

        CompletableFuture.allOf(
                futureA, futureB, futureC).join();

        List<Price> availablePrices = List.of(
                        futureA.join(),
                        futureB.join(),
                        futureC.join())
                .stream()
                .flatMap(Optional::stream)
                .toList();

        System.out.println("Available Suppliers: "
                + availablePrices.size());

        displayPrices(availablePrices);

        System.out.println(
                "Application continued without crashing.");
    }

    public static void main(String[] args) {

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        try {
            System.out.println("===== PRICE AGGREGATOR =====");

            double sequentialTime =
                    sequentialExecution();

            double executorTime =
                    executorExecution(executor);

            double completableTime =
                    completableFutureExecution(executor);

            failureHandling(executor);

            System.out.println("\n5. TIMING COMPARISON");

            System.out.printf(Locale.US,
                    "Sequential: %.2f ms%n", sequentialTime);

            System.out.printf(Locale.US,
                    "ExecutorService: %.2f ms%n", executorTime);

            System.out.printf(Locale.US,
                    "CompletableFuture: %.2f ms%n",
                    completableTime);

            System.out.printf(Locale.US,
                    "ExecutorService Speedup: %.2fx%n",
                    sequentialTime / executorTime);

            System.out.printf(Locale.US,
                    "CompletableFuture Speedup: %.2fx%n",
                    sequentialTime / completableTime);

            System.out.println("Async Version Faster: "
                    + (completableTime < sequentialTime));

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
            System.out.println("Execution interrupted.");

        } catch (ExecutionException e) {

            System.out.println(
                    "Supplier task failed: " + e.getCause());

        } finally {

            executor.shutdown();
            System.out.println("\nExecutor service shut down.");
        }
    }
}
