package combined;

public class EmailNotifier implements OrderObserver {
    @Override
    public void update(Order order) {
        System.out.println("Email sent to " + order.getCustomerName()
                + ": Order '" + order.getProduct()
                + "' is " + order.getStatus());
    }
}