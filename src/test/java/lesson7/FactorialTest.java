package lesson7;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class FactorialTest {

    @Test
    public void testPositiveNumber() {
        assertEquals(Factorial.calculate(5), 120L);
    }

    @Test
    public void testZero() {
        assertEquals(Factorial.calculate(0), 1L);
    }

    @Test
    public void testOne() {
        assertEquals(Factorial.calculate(1), 1L);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeNumber() {
        Factorial.calculate(-5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testTooLargeNumber() {
        Factorial.calculate(21);
    }
}