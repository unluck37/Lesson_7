package lesson7;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class TriangleTest {

    @Test
    public void testArea() {
        assertEquals(Triangle.calculateArea(6, 4),
                12.0, 0.0001);
    }

    @Test
    public void testFractionalArea() {
        assertEquals(Triangle.calculateArea(5, 3),
                7.5, 0.0001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testZeroBase() {
        Triangle.calculateArea(0, 4);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeHeight() {
        Triangle.calculateArea(6, -4);
    }
}