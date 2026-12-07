
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.ChronoUnit;

public class SubscriptionCalculator {

    public static void main(String[] args) {

        SubscriptionService service = new SubscriptionService();

        // Create subscriptions
        Subscription sub1 = new Subscription(
                101, "Arun",
                LocalDate.of(2026, 12, 1),
                3, 7
        );

        Subscription sub2 = new Subscription(
                102, "Bala",
                LocalDate.of(2026, 10, 1),
                6, 10
        );

        service.addSubscription(sub1);
        service.addSubscription(sub2);

        System.out.println("ALL SUBSCRIPTIONS:");
        service.displayAllSubscriptions();

        // 1. Find subscription using Optional
        System.out.println("\nSUBSCRIPTION LOOKUP:");

        Subscription subscription =
                service.getSubscriptionOrThrow(101);

        System.out.println(subscription);

        // 2. Calculate expiry date
        LocalDate expiryDate =
                subscription.getStartDate()
                        .plusMonths(subscription.getDurationMonths());

        System.out.println("\nEXPIRY DATE: " + expiryDate);

        // 3. Calculate days remaining
        LocalDate today = LocalDate.now();

        long daysRemaining =
                ChronoUnit.DAYS.between(today, expiryDate);

        System.out.println("DAYS REMAINING: " + daysRemaining);

        // 4. Calculate grace period end date
        LocalDate gracePeriodEnd =
                expiryDate.plusDays(subscription.getGracePeriodDays());

        System.out.println("GRACE PERIOD ENDS: " + gracePeriodEnd);

        // 5. Check subscription status
        if (today.isBefore(expiryDate)) {
            System.out.println("STATUS: ACTIVE");
        } else if (!today.isAfter(gracePeriodEnd)) {
            System.out.println("STATUS: IN GRACE PERIOD");
        } else {
            System.out.println("STATUS: EXPIRED");
        }

        // 6. IST to UTC conversion
        System.out.println("\nTIMEZONE CONVERSION:");

        ZoneId istZone = ZoneId.of("Asia/Kolkata");
        ZoneId utcZone = ZoneId.of("UTC");

        ZonedDateTime istTime =
                LocalDateTime.of(2026, 12, 7, 10, 30)
                        .atZone(istZone);

        ZonedDateTime utcTime =
                istTime.withZoneSameInstant(utcZone);

        System.out.println("IST TIME: " + istTime);
        System.out.println("UTC TIME: " + utcTime);

        // 7. UTC to IST conversion
        ZonedDateTime convertedBack =
                utcTime.withZoneSameInstant(istZone);

        System.out.println("CONVERTED BACK TO IST: " + convertedBack);

        // 8. Demonstrate missing subscription exception
        System.out.println("\nMISSING SUBSCRIPTION TEST:");

        try {
            service.getSubscriptionOrThrow(999);
        } catch (SubscriptionNotFoundException exception) {
            System.out.println(exception.getMessage());
        }
    }
}
