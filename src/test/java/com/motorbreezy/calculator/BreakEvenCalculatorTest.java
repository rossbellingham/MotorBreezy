package com.motorbreezy.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class BreakEvenCalculatorTest {
    @Test
    void calculatesAlternativePetrolMpgBreakEven() {
        assertEquals(47.8191,
                BreakEvenCalculator.requiredAlternativeMpg(58, 1.88, 1.55), 0.001);
    }
}
