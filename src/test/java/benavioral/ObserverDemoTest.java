package benavioral;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class ObserverDemoTest {

    @Test
    void observerDemoRunsWithoutExceptions() {
        assertDoesNotThrow(() -> ObserverDemo.main(new String[]{}));
    }
}