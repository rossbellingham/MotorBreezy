# MotorBreezy

A starter Java console application for comparing vehicle fuel economy and ownership costs.

## Requirements
- JDK 21 or later
- Maven 3.9 or later

Check installations with `java -version` and `mvn -version`.

## Run
From the project root:

```bash
mvn clean compile exec:java
```

Run tests:

```bash
mvn test
```

## Included
- UK imperial MPG conversion (1 imperial gallon = 4.54609 litres)
- Commute fuel cost estimates
- Petrol/diesel break-even MPG
- Illustrative vehicle-class MPG benchmarks
- Comparison of actual MPG against the class benchmark
- Annual ownership-cost estimate, including depreciation

## Important benchmark note
The figures in `VehicleBenchmarks` are illustrative placeholders, not official UK fleet averages. Replace them with properly sourced figures before relying on class comparisons. Real-world MPG varies with model, engine, age, transmission, driving conditions and driving style.

The initial benchmark table only supports petrol and diesel. Hybrid and electric benchmarks are intentionally not guessed.

## Assumptions
- Enter one-way commute distance; the app doubles it for the return journey.
- Weekly commuting assumes five days and annual commuting assumes 52 working weeks.
- Fuel prices are entered in pence per litre. (So enter what you see on the forecourt price board)
- MPG means UK/imperial MPG, not US MPG.
- Depreciation is purchase price minus expected resale value, divided by ownership years.
- Finance interest and tax-specific treatment are not modelled yet.
