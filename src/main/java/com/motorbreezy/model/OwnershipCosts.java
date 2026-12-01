package com.motorbreezy.model;

public record OwnershipCosts(
        double annualFuel, double annualInsurance, double annualVehicleTax,
        double annualServicing, double annualRepairs, double annualMot,
        double annualTyres, double purchasePrice, double expectedResaleValue,
        double ownershipYears) {
    public OwnershipCosts {
        double[] amounts = { annualFuel, annualInsurance, annualVehicleTax,
                annualServicing, annualRepairs, annualMot, annualTyres,
                purchasePrice, expectedResaleValue };
        for (double amount : amounts) {
            if (amount < 0 || !Double.isFinite(amount))
                throw new IllegalArgumentException("Costs and values must be finite and non-negative.");
        }
        if (ownershipYears <= 0 || !Double.isFinite(ownershipYears))
            throw new IllegalArgumentException("Ownership period must be greater than zero.");
    }
}
