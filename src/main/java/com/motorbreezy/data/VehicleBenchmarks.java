package com.motorbreezy.data;

import com.motorbreezy.model.FuelType;
import com.motorbreezy.model.VehicleClass;
import java.util.Map;

public final class VehicleBenchmarks {
    private VehicleBenchmarks() {}

    // Illustrative placeholders only. Replace with sourced, documented UK data.
    private static final Map<VehicleClass, Double> PETROL = Map.of(
            VehicleClass.SMALL_HATCHBACK, 48.0,
            VehicleClass.FAMILY_HATCHBACK, 42.0,
            VehicleClass.SALOON, 38.0,
            VehicleClass.ESTATE, 36.0,
            VehicleClass.SUV_4X4, 30.0,
            VehicleClass.SPORTS_CAR, 25.0,
            VehicleClass.PERFORMANCE_HATCHBACK, 30.0,
            VehicleClass.EXECUTIVE_SALOON, 32.0
    );

    private static final Map<VehicleClass, Double> DIESEL = Map.of(
            VehicleClass.SMALL_HATCHBACK, 60.0,
            VehicleClass.FAMILY_HATCHBACK, 55.0,
            VehicleClass.SALOON, 52.0,
            VehicleClass.ESTATE, 49.0,
            VehicleClass.SUV_4X4, 40.0,
            VehicleClass.SPORTS_CAR, 32.0,
            VehicleClass.PERFORMANCE_HATCHBACK, 38.0,
            VehicleClass.EXECUTIVE_SALOON, 45.0
    );

    public static double getAverageMpg(VehicleClass vehicleClass, FuelType fuelType) {
        Map<VehicleClass, Double> benchmarks = switch (fuelType) {
            case PETROL -> PETROL;
            case DIESEL -> DIESEL;
            default -> throw new IllegalArgumentException("No benchmark configured yet for " + fuelType);
        };
        Double result = benchmarks.get(vehicleClass);
        if (result == null) throw new IllegalArgumentException("No benchmark available for " + vehicleClass);
        return result;
    }
}
