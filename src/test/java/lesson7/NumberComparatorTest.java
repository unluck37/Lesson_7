package lesson7;

import org.testng.annotations.Test;

import static org.testng.Assert.*;

public class NumberComparatorTest {

    @Test
    public void testFirstNumberGreater() {
        assertEquals(NumberComparator.compare(10, 5), 1);
    }

    @Test
    public void testFirstNumberLess() {
        assertEquals(NumberComparator.compare(3, 7), -1);
    }

    @Test
    public void testNumbersEqual() {
        assertEquals(NumberComparator.compare(5, 5), 0);
    }
}