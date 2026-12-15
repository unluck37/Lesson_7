package lesson7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {

    @Test
    public void testAddition() {
        assertEquals(8, Calculator.add(5, 3));
    }

    @Test
    public void testSubtraction() {
        assertEquals(2, Calculator.subtract(5, 3));
    }

    @Test
    public void testMultiplication() {
        assertEquals(15, Calculator.multiply(5, 3));
    }

    @Test
    public void testDivision() {
        assertEquals(3.5, Calculator.divide(7, 2), 0.0001);
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> Calculator.divide(10, 0));
    }
}