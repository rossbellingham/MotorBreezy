package com.motorbreezy.calculator;

public final class FuelCalculator {
    public static final double LITRES_PER_IMPERIAL_GALLON = 4.54609;
    private FuelCalculator() {}

    public static double litresUsed(double miles, double mpg) {
        requirePositive(miles, "Miles");
        requirePositive(mpg, "MPG");
        return (miles / mpg) * LITRES_PER_IMPERIAL_GALLON;
    }

    public static double journeyCost(double miles, double mpg, double pricePerLitrePounds) {
        requirePositive(pricePerLitrePounds, "Price per litre");
        return litresUsed(miles, mpg) * pricePerLitrePounds;
    }

    private static void requirePositive(double value, String label) {
        if (value <= 0 || !Double.isFinite(value))
            throw new IllegalArgumentException(label + " must be finite and greater than zero.");
    }
}
