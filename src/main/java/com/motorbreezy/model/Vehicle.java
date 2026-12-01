package com.motorbreezy.model;

public record Vehicle(
        String make, String model, int year, VehicleClass vehicleClass,
        FuelType fuelType, double averageMpg, double purchasePrice) {
    public Vehicle {
        if (make == null || make.isBlank()) throw new IllegalArgumentException("Make is required.");
        if (model == null || model.isBlank()) throw new IllegalArgumentException("Model is required.");
        if (year < 1886) throw new IllegalArgumentException("Invalid vehicle year.");
        if (vehicleClass == null || fuelType == null) throw new IllegalArgumentException("Class and fuel type are required.");
        if (averageMpg <= 0 || !Double.isFinite(averageMpg)) throw new IllegalArgumentException("MPG must be greater than zero.");
        if (purchasePrice < 0 || !Double.isFinite(purchasePrice)) throw new IllegalArgumentException("Purchase price cannot be negative.");
    }
}
