package com.motorbreezy.service;

import com.motorbreezy.calculator.FuelCalculator;
import com.motorbreezy.data.VehicleBenchmarks;
import com.motorbreezy.model.Vehicle;

public class VehicleComparisonService {
    public double annualCommuteFuelCost(Vehicle vehicle, double oneWayMiles,
            double pricePerLitrePounds, int commuteDaysPerWeek, int workingWeeksPerYear) {
        if (commuteDaysPerWeek <= 0 || workingWeeksPerYear <= 0)
            throw new IllegalArgumentException("Commute days and working weeks must be greater than zero.");
        double dailyCost = FuelCalculator.journeyCost(
                oneWayMiles * 2, vehicle.averageMpg(), pricePerLitrePounds);
        return dailyCost * commuteDaysPerWeek * workingWeeksPerYear;
    }

    public double percentageAboveClassBenchmark(Vehicle vehicle) {
        double benchmark = VehicleBenchmarks.getAverageMpg(vehicle.vehicleClass(), vehicle.fuelType());
        return ((vehicle.averageMpg() - benchmark) / benchmark) * 100.0;
    }
}
