package lesson7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TriangleTest {

    @Test
    public void testArea() {
        assertEquals(12.0,
                Triangle.calculateArea(6, 4), 0.0001);
    }

    @Test
    public void testFractionalArea() {
        assertEquals(7.5,
                Triangle.calculateArea(5, 3), 0.0001);
    }

    @Test
    public void testZeroBase() {
        assertThrows(IllegalArgumentException.class,
                () -> Triangle.calculateArea(0, 4));
    }

    @Test
    public void testNegativeHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> Triangle.calculateArea(6, -4));
    }
}