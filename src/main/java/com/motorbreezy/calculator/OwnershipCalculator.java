package com.motorbreezy.calculator;

import com.motorbreezy.model.OwnershipCosts;

public final class OwnershipCalculator {
    private OwnershipCalculator() {}

    public static double annualDepreciation(OwnershipCosts costs) {
        return (costs.purchasePrice() - costs.expectedResaleValue()) / costs.ownershipYears();
    }

    public static double annualCost(OwnershipCosts costs) {
        double runningCosts = costs.annualFuel() + costs.annualInsurance()
                + costs.annualVehicleTax() + costs.annualServicing()
                + costs.annualRepairs() + costs.annualMot() + costs.annualTyres();
        return runningCosts + annualDepreciation(costs);
    }
}
