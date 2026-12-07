
import java.time.LocalDate;

public class Subscription {

    private int subscriptionId;
    private String customerName;
    private LocalDate startDate;
    private int durationMonths;
    private int gracePeriodDays;

    public Subscription(int subscriptionId, String customerName,
                        LocalDate startDate, int durationMonths,
                        int gracePeriodDays) {

        this.subscriptionId = subscriptionId;
        this.customerName = customerName;
        this.startDate = startDate;
        this.durationMonths = durationMonths;
        this.gracePeriodDays = gracePeriodDays;
    }

    public int getSubscriptionId() {
        return subscriptionId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public int getGracePeriodDays() {
        return gracePeriodDays;
    }

    @Override
    public String toString() {
        return "Subscription ID: " + subscriptionId
                + ", Customer: " + customerName
                + ", Start Date: " + startDate
                + ", Duration: " + durationMonths + " months"
                + ", Grace Period: " + gracePeriodDays + " days";
    }
}
