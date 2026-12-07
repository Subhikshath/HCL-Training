
public class Order {

    private int orderId;
    private String customerName;
    private String category;
    private String productName;
    private int quantity;
    private double price;
    private String status;

    public Order(int orderId, String customerName,
                 String category, String productName,
                 int quantity, double price, String status) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.category = category;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.status = status;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getCategory() {
        return category;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public double getRevenue() {
        return quantity * price;
    }

    @Override
    public String toString() {
        return orderId + " | " + customerName
                + " | " + productName
                + " | " + quantity
                + " | Rs." + price
                + " | " + status;
    }
}
