package combined;

public class Order {
    private final String customerName;
    private final String product;
    private final double price;
    private final String status;

    private Order(Builder builder) {
        this.customerName = builder.customerName;
        this.product = builder.product;
        this.price = builder.price;
        this.status = builder.status;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getProduct() {
        return product;
    }

    public double getPrice() {
        return price;
    }

    public String getStatus() {
        return status;
    }

    public static class Builder {
        private final String customerName;
        private final String product;
        private final double price;
        private String status = "PENDING";

        public Builder(String customerName, String product, double price) {
            this.customerName = customerName;
            this.product = product;
            this.price = price;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Order build() {
            return new Order(this);
        }
    }

    @Override
    public String toString() {
        return "Order{" +
                "customerName='" + customerName + '\'' +
                ", product='" + product + '\'' +
                ", price=" + price +
                ", status='" + status + '\'' +
                '}';
    }
}