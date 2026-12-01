package com.motorbreezy;

import com.motorbreezy.calculator.BreakEvenCalculator;
import com.motorbreezy.calculator.FuelCalculator;
import com.motorbreezy.calculator.OwnershipCalculator;
import com.motorbreezy.data.VehicleBenchmarks;
import com.motorbreezy.model.FuelType;
import com.motorbreezy.model.OwnershipCosts;
import com.motorbreezy.model.VehicleClass;

import java.util.Scanner;

public class Main {
    private static final int WORKING_DAYS_PER_WEEK = 5;
    private static final int WORKING_WEEKS_PER_YEAR = 52;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                System.out.print("Choose an option: ");
                String choice = scanner.nextLine().trim();
                try {
                    switch (choice) {
                        case "1" -> calculateCommute(scanner);
                        case "2" -> compareWithClassAverage(scanner);
                        case "3" -> calculateBreakEven(scanner);
                        case "4" -> calculateOwnershipCost(scanner);
                        case "0" -> running = false;
                        default -> System.out.println("Please choose 0, 1, 2, 3 or 4.");
                    }
                } catch (IllegalArgumentException | ArithmeticException ex) {
                    System.out.println("Unable to calculate: " + ex.getMessage());
                }
                System.out.println();
            }
        }
        System.out.println("Thanks for using MotorBreezy.");
    }

    private static void printMenu() {
        System.out.println("\n========================================");
        System.out.println("                 MOTORBREEZY");
        System.out.println("          Vehicle Economy Analyser");
        System.out.println("========================================");
        System.out.println("1. Calculate commute fuel costs");
        System.out.println("2. Compare MPG with class average");
        System.out.println("3. Calculate fuel break-even MPG");
        System.out.println("4. Estimate annual ownership cost");
        System.out.println("0. Exit");
    }

    private static void calculateCommute(Scanner scanner) {
        double oneWayMiles = readPositiveDouble(scanner, "One-way commute distance (miles): ");
        double petrolPence = readPositiveDouble(scanner, "Petrol price (pence/litre): ");
        double dieselPence = readPositiveDouble(scanner, "Diesel price (pence/litre): ");
        double petrolMpg = readPositiveDouble(scanner, "Petrol vehicle average MPG: ");
        double dieselMpg = readPositiveDouble(scanner, "Diesel vehicle average MPG: ");

        double roundTripMiles = oneWayMiles * 2;
        double petrolDaily = FuelCalculator.journeyCost(roundTripMiles, petrolMpg, petrolPence / 100.0);
        double dieselDaily = FuelCalculator.journeyCost(roundTripMiles, dieselMpg, dieselPence / 100.0);
        double petrolAnnual = annualCost(petrolDaily);
        double dieselAnnual = annualCost(dieselDaily);

        System.out.printf("%nRound trip: %.1f miles%n", roundTripMiles);
        System.out.printf("Petrol: £%.2f/day | £%.2f/week | £%.2f/year%n",
                petrolDaily, petrolDaily * WORKING_DAYS_PER_WEEK, petrolAnnual);
        System.out.printf("Diesel: £%.2f/day | £%.2f/week | £%.2f/year%n",
                dieselDaily, dieselDaily * WORKING_DAYS_PER_WEEK, dieselAnnual);

        double difference = Math.abs(petrolAnnual - dieselAnnual);
        if (Math.abs(petrolAnnual - dieselAnnual) < 0.005) {
            System.out.println("The estimated fuel costs are effectively equal.");
        } else if (petrolAnnual < dieselAnnual) {
            System.out.printf("Petrol is cheaper by approximately £%.2f per year.%n", difference);
        } else {
            System.out.printf("Diesel is cheaper by approximately £%.2f per year.%n", difference);
        }
    }

    private static void compareWithClassAverage(Scanner scanner) {
        VehicleClass vehicleClass = readEnum(scanner, VehicleClass.class, "Vehicle class");
        FuelType fuelType = readEnum(scanner, FuelType.class, "Fuel type");
        double actualMpg = readPositiveDouble(scanner, "Your vehicle's average MPG: ");

        double benchmark = VehicleBenchmarks.getAverageMpg(vehicleClass, fuelType);
        double percentage = ((actualMpg - benchmark) / benchmark) * 100.0;

        System.out.printf("Illustrative %s %s benchmark: %.1f MPG%n", fuelType, vehicleClass, benchmark);
        System.out.printf("Your vehicle: %.1f MPG%n", actualMpg);
        if (Math.abs(percentage) < 0.05) {
            System.out.println("Your vehicle is approximately in line with the benchmark.");
        } else if (percentage > 0) {
            System.out.printf("You are %.1f%% above the benchmark (better MPG).%n", percentage);
        } else {
            System.out.printf("You are %.1f%% below the benchmark (lower MPG).%n", Math.abs(percentage));
        }
        System.out.println("Note: benchmarks are illustrative placeholders; see README.md.");
    }

    private static void calculateBreakEven(Scanner scanner) {
        double currentMpg = readPositiveDouble(scanner, "Current vehicle MPG: ");
        double currentPricePence = readPositiveDouble(scanner, "Current fuel price (pence/litre): ");
        double alternativePricePence = readPositiveDouble(scanner, "Alternative fuel price (pence/litre): ");
        double requiredMpg = BreakEvenCalculator.requiredAlternativeMpg(
                currentMpg, currentPricePence / 100.0, alternativePricePence / 100.0);
        System.out.printf("The alternative vehicle needs %.1f MPG to match the current fuel cost.%n", requiredMpg);
    }

    private static void calculateOwnershipCost(Scanner scanner) {
        System.out.println("Enter annual costs in pounds.");
        double fuel = readNonNegativeDouble(scanner, "Annual fuel cost: £");
        double insurance = readNonNegativeDouble(scanner, "Annual insurance: £");
        double vehicleTax = readNonNegativeDouble(scanner, "Annual vehicle tax: £");
        double servicing = readNonNegativeDouble(scanner, "Annual servicing: £");
        double repairs = readNonNegativeDouble(scanner, "Annual repairs allowance: £");
        double mot = readNonNegativeDouble(scanner, "Annual MOT cost: £");
        double tyres = readNonNegativeDouble(scanner, "Annual tyres allowance: £");
        double purchasePrice = readNonNegativeDouble(scanner, "Purchase price: £");
        double resaleValue = readNonNegativeDouble(scanner, "Expected resale value: £");
        double years = readPositiveDouble(scanner, "Ownership period (years): ");

        OwnershipCosts costs = new OwnershipCosts(fuel, insurance, vehicleTax, servicing,
                repairs, mot, tyres, purchasePrice, resaleValue, years);
        double annualTotal = OwnershipCalculator.annualCost(costs);
        System.out.printf("%nEstimated annual ownership cost: £%.2f%n", annualTotal);
        System.out.printf("Estimated total over %.1f years: £%.2f%n", years, annualTotal * years);
        System.out.printf("Annual depreciation allowance: £%.2f%n",
                OwnershipCalculator.annualDepreciation(costs));
    }

    private static double annualCost(double dailyCost) {
        return dailyCost * WORKING_DAYS_PER_WEEK * WORKING_WEEKS_PER_YEAR;
    }

    private static double readPositiveDouble(Scanner scanner, String prompt) {
        double value = readDouble(scanner, prompt);
        if (value <= 0) throw new IllegalArgumentException("Value must be greater than zero.");
        return value;
    }

    private static double readNonNegativeDouble(Scanner scanner, String prompt) {
        double value = readDouble(scanner, prompt);
        if (value < 0) throw new IllegalArgumentException("Value cannot be negative.");
        return value;
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        try {
            double value = Double.parseDouble(scanner.nextLine().trim());
            if (!Double.isFinite(value)) throw new NumberFormatException();
            return value;
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Please enter a valid number.");
        }
    }

    private static <E extends Enum<E>> E readEnum(Scanner scanner, Class<E> enumType, String label) {
        System.out.println(label + " options:");
        for (E value : enumType.getEnumConstants()) System.out.println(" - " + value);
        System.out.print("Enter an option exactly as shown: ");
        String input = scanner.nextLine().trim().toUpperCase().replace(' ', '_');
        try {
            return Enum.valueOf(enumType, input);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Unknown " + label.toLowerCase() + ": " + input);
        }
    }
}
