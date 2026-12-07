
import java.util.concurrent.Callable;

public class Supplier implements Callable<Supplier.PriceQuote> {

    private String supplierName;
    private double price;
    private int delay;
    private boolean shouldFail;

    public Supplier(String supplierName, double price,
                    int delay, boolean shouldFail) {

        this.supplierName = supplierName;
        this.price = price;
        this.delay = delay;
        this.shouldFail = shouldFail;
    }

    @Override
    public PriceQuote call() throws Exception {

        Thread.sleep(delay);

        if (shouldFail) {
            throw new Exception(supplierName + " failed!");
        }

        return new PriceQuote(supplierName, price, false);
    }

    public static class PriceQuote {

        private String supplierName;
        private double price;
        private boolean failed;

        public PriceQuote(String supplierName,
                          double price, boolean failed) {

            this.supplierName = supplierName;
            this.price = price;
            this.failed = failed;
        }

        public String getSupplierName() {
            return supplierName;
        }

        public double getPrice() {
            return price;
        }

        public boolean isFailed() {
            return failed;
        }
    }
}
