package com.motorbreezy.calculator;

public final class BreakEvenCalculator {
    private BreakEvenCalculator() {}

    public static double requiredAlternativeMpg(
            double currentMpg, double currentPricePerLitre, double alternativePricePerLitre) {
        if (currentMpg <= 0 || currentPricePerLitre <= 0 || alternativePricePerLitre <= 0)
            throw new IllegalArgumentException("MPG and fuel prices must be greater than zero.");
        return currentMpg * alternativePricePerLitre / currentPricePerLitre;
    }
}
