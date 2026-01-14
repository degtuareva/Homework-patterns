package structural;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SocketAdapterTest {

    @Test
    void adapterConverts120vTo12v() {
        SocketAdapter adapter = new SocketAdapter();
        assertEquals(12, adapter.getVolts());
    }
}