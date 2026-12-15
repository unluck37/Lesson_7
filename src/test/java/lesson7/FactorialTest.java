package lesson7;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {
    @Test
    public void testPositiveNumber() {
        assertEquals(120L, Factorial.calculate(5));
    }

    @Test
    public void testZero() {
        assertEquals(1L, Factorial.calculate(0));
    }

    @Test
    public void testOne() {
        assertEquals(1L, Factorial.calculate(1));
    }

    @Test
    public void testNegativeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.calculate(-5));
    }

    @Test
    public void testTooLargeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> Factorial.calculate(21));
    }
}