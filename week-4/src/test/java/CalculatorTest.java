import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {

    private Calculator calculator = new Calculator();
    private final double DELTA = 0.001;

    @BeforeEach
    public void clearCalculator() {
        calculator.reset();
    }

    @Test
    public void testAdd() {
        calculator.add(1);
        calculator.add(2);
        assertEquals(3, calculator.getResult(), DELTA, "The sum of numbers 1 and 2 is incorrect");
    }

    @Test
    public void testSubtract() {
        calculator.add(10);
        calculator.subtract(2);
        assertEquals(8, calculator.getResult(), DELTA, "The difference between 10 and 2 is incorrect");
    }

    @Test
    @DisplayName("Test division 8 / 2")
    public void testDivide() {
        calculator.add(8);
        calculator.divide(2);
        assertEquals(4, calculator.getResult(), DELTA, "Division 8/2 is incorrect");
    }

    @Test
    @DisplayName("Test division by zero")
    public void testDivideByZero() {
        ArithmeticException exception =
                assertThrows(ArithmeticException.class, () -> calculator.divide(0));
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    @Test
    public void testMultiply() {
        calculator.add(5);
        calculator.multiply(3);
        assertEquals(15, calculator.getResult(), DELTA, "Multiplying 5 by 3 is incorrect");
    }

    @Test
    public void testMultiplyByZero() {
        calculator.add(5);
        calculator.multiply(0);
        assertEquals(0, calculator.getResult(), DELTA, "Multiplying by 0 should give 0");
    }

    @Test
    public void testAddDoubles() {
        calculator.add(1.5);
        calculator.add(2.3);
        assertEquals(3.8, calculator.getResult(), DELTA, "The sum of 1.5 and 2.3 is incorrect");
    }

    @Test
    public void testDivideDoubles() {
        calculator.add(10);
        calculator.divide(3);
        assertEquals(3.333, calculator.getResult(), DELTA, "Division 10/3 is incorrect");
    }
}
