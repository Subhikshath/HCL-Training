
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SubscriptionService {

    private List<Subscription> subscriptions = new ArrayList<>();

    // Add subscription
    public void addSubscription(Subscription subscription) {
        subscriptions.add(subscription);
    }

    // Old null-based lookup approach
    public Subscription findSubscriptionOld(int id) {

        for (Subscription subscription : subscriptions) {
            if (subscription.getSubscriptionId() == id) {
                return subscription;
            }
        }

        return null;
    }

    // New Optional-based lookup approach
    public Optional<Subscription> findSubscription(int id) {

        return subscriptions.stream()
                .filter(subscription ->
                        subscription.getSubscriptionId() == id)
                .findFirst();
    }

    // Find subscription or throw custom exception
    public Subscription getSubscriptionOrThrow(int id) {

        return findSubscription(id)
                .orElseThrow(() ->
                        new SubscriptionNotFoundException(
                                "Subscription with ID " + id + " not found"
                        ));
    }

    public void displayAllSubscriptions() {

        subscriptions.forEach(System.out::println);
    }
}
