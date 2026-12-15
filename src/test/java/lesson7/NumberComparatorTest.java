package lesson7;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class NumberComparatorTest {

    @Test
    public void testFirstNumberGreater() {
        assertEquals(1, NumberComparator.compare(10, 5));
    }

    @Test
    public void testFirstNumberLess() {
        assertEquals(-1, NumberComparator.compare(3, 7));
    }

    @Test
    public void testNumbersEqual() {
        assertEquals(0, NumberComparator.compare(5, 5));
    }
}