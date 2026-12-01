package com.motorbreezy.calculator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FuelCalculatorTest {
    @Test
    void calculatesLitresUsingUkImperialMpg() {
        assertEquals(3.1352, FuelCalculator.litresUsed(40, 58), 0.001);
    }

    @Test
    void calculatesDieselCommuteCost() {
        assertEquals(5.89, FuelCalculator.journeyCost(40, 58, 1.88), 0.01);
    }

    @Test
    void rejectsZeroMpg() {
        assertThrows(IllegalArgumentException.class, () -> FuelCalculator.litresUsed(40, 0));
    }
}
