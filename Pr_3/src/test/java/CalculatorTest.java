import org.example.Calculator;
import org.example.InvalidInputException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    void testAdd() throws InvalidInputException {
        assertEquals(5.0, calculator.add(2.0, 3.0), 1e-9);
        assertEquals(-1.0, calculator.add(2.0, -3.0), 1e-9);
        assertEquals(0.3, calculator.add(0.1, 0.2), 1e-9);
    }

    @Test
    void testSubtract() throws InvalidInputException {
        assertEquals(2.0, calculator.subtract(5.0, 3.0), 1e-9);
        assertEquals(-5.0, calculator.subtract(-2.0, 3.0), 1e-9);
        assertEquals(0.0, calculator.subtract(4.5, 4.5), 1e-9);
    }

    @Test
    void testMultiply() throws InvalidInputException {
        assertEquals(15.0, calculator.multiply(3.0, 5.0), 1e-9);
        assertEquals(-15.0, calculator.multiply(-3.0, 5.0), 1e-9);
        assertEquals(0.0, calculator.multiply(100.0, 0.0), 1e-9);
    }

    @Test
    void testDivide() throws InvalidInputException {
        assertEquals(2.5, calculator.divide(5.0, 2.0), 1e-9);
        assertEquals(-2.0, calculator.divide(-6.0, 3.0), 1e-9);
        assertEquals(0.0, calculator.divide(0.0, 5.0), 1e-9);
    }

    @Test
    void testDivideByZero() {
        assertThrows(ArithmeticException.class, () -> calculator.divide(10.0, 0.0));
    }

    @Test
    void testInvalidInputNaN() {
        assertThrows(InvalidInputException.class, () -> calculator.add(Double.NaN, 1.0));
        assertThrows(InvalidInputException.class, () -> calculator.subtract(1.0, Double.NaN));
    }

    @Test
    void testInvalidInputInfinity() {
        assertThrows(InvalidInputException.class, () -> calculator.multiply(Double.POSITIVE_INFINITY, 1.0));
        assertThrows(InvalidInputException.class, () -> calculator.divide(1.0, Double.NEGATIVE_INFINITY));
    }
}