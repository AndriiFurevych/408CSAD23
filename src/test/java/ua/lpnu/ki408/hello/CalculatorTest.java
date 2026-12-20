package ua.lpnu.ki408.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CalculatorTest {

    @Test
    void BasicAddition() {
        assertEquals(5, Calculator.add(2, 3));
    }

    @Test
    void NegativeNumbers() {
        assertEquals(-5, Calculator.add(-2, -3));
        assertEquals(-1, Calculator.add(2, -3));
    }
}
