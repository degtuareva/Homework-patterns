package creational;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ComputerTest {

    @Test
    void builderCreatesComputerWithCorrectFields() {
        Computer pc = new Computer.Builder("Intel i5")
                .ram(16)
                .storage(512)
                .gpu("GTX 1660")
                .build();

        assertEquals("Intel i5", pc.getCpu());
        assertEquals(16, pc.getRam());
        assertEquals(512, pc.getStorage());
        assertEquals("GTX 1660", pc.getGpu());
    }
}