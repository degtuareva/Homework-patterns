package combined;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class OrderProcessingServiceTest {

    static class TestObserver implements OrderObserver {
        private boolean called = false;
        private Order receivedOrder = null;

        @Override
        public void update(Order order) {
            this.called = true;
            this.receivedOrder = order;
        }

        public boolean isCalled() {
            return called;
        }

        public Order getReceivedOrder() {
            return receivedOrder;
        }
    }

    @Test
    void processOrderNotifiesObservers() {
        OrderProcessingService service = new OrderProcessingService();
        TestObserver observer = new TestObserver();
        service.addObserver(observer);

        Order order = new Order.Builder("Иван Иванов", "Java Book", 49.99)
                .status("SHIPPED")
                .build();

        service.processOrder(order);

        assertTrue(observer.isCalled());
        assertNotNull(observer.getReceivedOrder());
        assertEquals("Java Book", observer.getReceivedOrder().getProduct());
    }

    @Test
    void removedObserverIsNotNotified() {
        OrderProcessingService service = new OrderProcessingService();
        TestObserver observer = new TestObserver();
        service.addObserver(observer);
        service.removeObserver(observer);

        Order order = new Order.Builder("Иван Иванов", "Java Book", 49.99)
                .status("SHIPPED")
                .build();

        service.processOrder(order);

        assertFalse(observer.isCalled());
    }
}