package comp2603lab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {
    private Calculator calc;
    @BeforeEach
    void setUp() {
        calc = new Calculator();
    }
    @Test
    @DisplayName("add: positive numbers")
    void testAddPositive() {
        assertEquals(5, calc.add(2, 3));
    }
    @Test
    @DisplayName("add: negative numbers")
    void testAddNegative() {
        assertEquals(-5, calc.add(-2, -3));
        assertEquals(2, calc.add(5, -3));
    }
    @Test
    @DisplayName("add: with zero")
    void testAddZero() {
        assertEquals(7, calc.add(7, 0));
        assertEquals(0, calc.add(0, 0));
    }
    @Test
    @DisplayName("subtract: basic")
    void testSubtract() {
        assertEquals(2, calc.subtract(5, 3));
        assertEquals(-2, calc.subtract(3, 5));
    }
}