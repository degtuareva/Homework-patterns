package combined;

public class CombinedDemo {
    public static void main(String[] args) {
        OrderProcessingService service = new OrderProcessingService();
        service.addObserver(new EmailNotifier());

        Order order = new Order.Builder("Иван Иванов", "Java Book", 49.99)
                .status("SHIPPED")
                .build();

        service.processOrder(order);
    }
}