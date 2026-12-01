package com.motorbreezy.calculator;

import com.motorbreezy.model.OwnershipCosts;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class OwnershipCalculatorTest {
    @Test
    void calculatesAnnualOwnershipCostIncludingDepreciation() {
        OwnershipCosts costs = new OwnershipCosts(
                1500, 650, 200, 300, 250, 55, 150, 12000, 6000, 5);
        assertEquals(4305, OwnershipCalculator.annualCost(costs), 0.001);
        assertEquals(1200, OwnershipCalculator.annualDepreciation(costs), 0.001);
    }
}
