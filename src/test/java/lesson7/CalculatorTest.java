package lesson7;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class CalculatorTest {

    @Test
    public void testAddition() {
        assertEquals(Calculator.add(5, 3), 8);
    }

    @Test
    public void testSubtraction() {
        assertEquals(Calculator.subtract(5, 3), 2);
    }

    @Test
    public void testMultiplication() {
        assertEquals(Calculator.multiply(5, 3), 15);
    }

    @Test
    public void testDivision() {
        assertEquals(Calculator.divide(7, 2), 3.5, 0.0001);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivisionByZero() {
        Calculator.divide(10, 0);
    }
}