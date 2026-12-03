import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class SubscriptionCalculator {

    private static final int GRACE_DAYS = 5;

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

  
    record Subscription(
            int id,
            String customer,
            String plan,
            LocalDate startDate,
            int months
    ) {
        Subscription {
            if (id <= 0 || months <= 0) {
                throw new IllegalArgumentException(
                        "ID and months must be positive");
            }

            Objects.requireNonNull(customer);
            Objects.requireNonNull(plan);
            Objects.requireNonNull(startDate);
        }

        public LocalDate expiryDate() {
            return startDate.plusMonths(months);
        }

        public LocalDate graceEndDate() {
            return expiryDate().plusDays(GRACE_DAYS);
        }
    }

   
    static class SubscriptionNotFoundException
            extends RuntimeException {

        public SubscriptionNotFoundException(String message) {
            super(message);
        }
    }

    
    static class SubscriptionService {

        private final Map<Integer, Subscription> subscriptions =
                new HashMap<>();

        public void addSubscription(Subscription subscription) {
            Objects.requireNonNull(subscription);
            subscriptions.put(subscription.id(), subscription);
        }

        public Optional<Subscription> findById(int id) {

            return Optional.ofNullable(
                    subscriptions.get(id)
            );
        }

        public Subscription getSubscription(int id) {

            return findById(id)
                    .orElseThrow(() ->
                            new SubscriptionNotFoundException(
                                    "Subscription not found: " + id
                            ));
        }
    }

    
    public static long daysRemaining(
            Subscription subscription, LocalDate today) {

        return Math.max(0, ChronoUnit.DAYS.between(
                today, subscription.expiryDate()));
    }

    
    public static String getStatus(
            Subscription subscription, LocalDate today) {

        if (today.isBefore(subscription.startDate())) {
            return "NOT STARTED";
        }

        if (today.isBefore(subscription.expiryDate())) {
            return "ACTIVE";
        }

        if (today.isBefore(subscription.graceEndDate())) {
            return "GRACE PERIOD";
        }

        return "EXPIRED";
    }

    
    public static void displaySubscription(
            Subscription subscription, LocalDate today) {

        Period period = Period.between(
                subscription.startDate(),
                subscription.expiryDate()
        );

        System.out.println("Subscription ID: "
                + subscription.id());

        System.out.println("Customer: "
                + subscription.customer());

        System.out.println("Plan: "
                + subscription.plan());

        System.out.println("Start Date: "
                + subscription.startDate().format(DATE_FORMAT));

        System.out.println("Expiry Date: "
                + subscription.expiryDate().format(DATE_FORMAT));

        System.out.println("Grace Period Ends: "
                + subscription.graceEndDate().format(DATE_FORMAT));

        System.out.println("Days Remaining: "
                + daysRemaining(subscription, today));

        System.out.println("Subscription Period: "
                + period.toTotalMonths() + " month(s), "
                + period.getDays() + " day(s)");

        System.out.println("Status: "
                + getStatus(subscription, today));

        System.out.println("------------------------------");
    }

    public static void main(String[] args) {

        SubscriptionService service =
                new SubscriptionService();

        
        LocalDate today = LocalDate.of(2026, 12, 15);

        service.addSubscription(new Subscription(
                101, "Arun", "Monthly",
                LocalDate.of(2026, 12, 1), 1
        ));

        service.addSubscription(new Subscription(
                102, "Priya", "Quarterly",
                LocalDate.of(2026, 9, 12), 3
        ));

        service.addSubscription(new Subscription(
                103, "Divya", "Monthly",
                LocalDate.of(2026, 10, 1), 1
        ));

        System.out.println("===== SUBSCRIPTION CALCULATOR =====");

        System.out.println("Reference Date: "
                + today.format(DATE_FORMAT));

        
        System.out.println("\n1. SUBSCRIPTION DETAILS");

        displaySubscription(
                service.getSubscription(101), today);

        displaySubscription(
                service.getSubscription(102), today);

        displaySubscription(
                service.getSubscription(103), today);

        Optional<String> plan = Optional.of("Premium");

        System.out.println("\n2. OPTIONAL.OF");
        System.out.println("Plan: " + plan.orElse("Basic"));

       
        Optional<String> emptyPlan = Optional.empty();

        System.out.println("\n3. OPTIONAL.EMPTY");
        System.out.println("Plan: "
                + emptyPlan.orElse("Basic"));

       
        String customerName = service.findById(101)
                .map(Subscription::customer)
                .orElse("Unknown Customer");

        System.out.println("\n4. OPTIONAL MAP");
        System.out.println("Customer: " + customerName);

        
        Optional<LocalDate> expiry = Optional.of(101)
                .flatMap(service::findById)
                .map(Subscription::expiryDate);

        System.out.println("\n5. OPTIONAL FLATMAP");

        System.out.println("Expiry: "
                + expiry.map(date -> date.format(DATE_FORMAT))
                        .orElse("Unavailable"));

       
        String missingCustomer = service.findById(999)
                .map(Subscription::customer)
                .orElseGet(() -> "Guest Customer");

        System.out.println("\n6. OPTIONAL ORELSEGET");
        System.out.println("Customer: " + missingCustomer);

        
        System.out.println("\n7. CUSTOM EXCEPTION");

        try {
            service.getSubscription(999);
        } catch (SubscriptionNotFoundException e) {
            System.out.println(e.getMessage());
        }

       
        LocalDateTime localDateTime =
                LocalDateTime.of(2026, 12, 15, 10, 0);

        ZonedDateTime istTime = localDateTime.atZone(
                ZoneId.of("Asia/Kolkata"));

        ZonedDateTime utcTime = istTime.withZoneSameInstant(
                ZoneId.of("UTC"));

        DateTimeFormatter timeFormatter =
                DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy HH:mm z", Locale.ENGLISH);

        System.out.println("\n8. TIME ZONE CONVERSION");

        System.out.println("IST: "
                + istTime.format(timeFormatter));

        System.out.println("UTC: "
                + utcTime.format(timeFormatter));

        
        LocalDateTime startTime =
                LocalDateTime.of(2026, 12, 15, 10, 0);

        LocalDateTime endTime =
                LocalDateTime.of(2026, 12, 16, 10, 0);

        Duration duration = Duration.between(
                startTime, endTime);

        System.out.println("\n9. DURATION");
        System.out.println("Remaining Hours: "
                + duration.toHours());

        
        System.out.println("\n10. TEST CASES");

        Subscription subscription =
                service.getSubscription(101);

        System.out.println("Before Start: "
                + getStatus(subscription,
                        subscription.startDate().minusDays(1)));

        System.out.println("On Expiry Date: "
                + getStatus(subscription,
                        subscription.expiryDate()));

        System.out.println("On Grace End Date: "
                + getStatus(subscription,
                        subscription.graceEndDate()));

        System.out.println("Missing ID is Empty: "
                + service.findById(999).isEmpty());

        try {
            new Subscription(
                    104, "Test", "Monthly", today, -1);
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid Input: "
                    + e.getMessage());
        }
    }
}