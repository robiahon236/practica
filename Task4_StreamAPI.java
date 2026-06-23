import java.util.*;
import java.util.stream.*;

public class Task4_StreamAPI {

    static class Car implements Comparable<Car> {
        private String vin;
        private String model;
        private String manufacturer;
        private int year;
        private double mileage;
        private double price;

        public Car(String vin, String model, String manufacturer,
                   int year, double mileage, double price) {
            this.vin = vin;
            this.model = model;
            this.manufacturer = manufacturer;
            this.year = year;
            this.mileage = mileage;
            this.price = price;
        }

        public String getVin()          { return vin; }
        public String getModel()        { return model; }
        public String getManufacturer() { return manufacturer; }
        public int    getYear()         { return year; }
        public double getMileage()      { return mileage; }
        public double getPrice()        { return price; }

        @Override
        public int compareTo(Car other) {
            return Integer.compare(other.year, this.year);
        }

        @Override
        public String toString() {
            return String.format("Car{VIN='%s', model='%s', manufacturer='%s', " +
                            "year=%d, mileage=%.0f км, price=%.0f}",
                    vin, model, manufacturer, year, mileage, price);
        }
    }

    public static void main(String[] args) {
        List<Car> cars = Arrays.asList(
                new Car("V01", "Camry",      "Toyota",     2022, 25_000,  2_500_000),
                new Car("V02", "X5",         "BMW",        2020, 80_000,  5_000_000),
                new Car("V03", "A4",         "Audi",       2019, 45_000,  3_200_000),
                new Car("V04", "Model 3",    "Tesla",      2023, 10_000,  4_000_000),
                new Car("V05", "Civic",      "Honda",      2018, 120_000, 1_200_000),
                new Car("V06", "Mustang",    "Ford",       2021, 30_000,  3_500_000),
                new Car("V07", "C-Class",    "Mercedes",   2022, 15_000,  4_800_000),
                new Car("V08", "Passat",     "Volkswagen", 2017, 95_000,    900_000),
                new Car("V09", "Corolla",    "Toyota",     2021, 40_000,  1_800_000),
                new Car("V10", "Q7",         "Audi",       2023, 5_000,   6_500_000),
                new Car("V11", "3 Series",   "BMW",        2020, 55_000,  3_900_000),
                new Car("V12", "Model S",    "Tesla",      2022, 20_000,  7_000_000),
                new Car("V13", "RAV4",       "Toyota",     2019, 70_000,  2_100_000),
                new Car("V14", "GLE",        "Mercedes",   2021, 35_000,  5_500_000),
                new Car("V15", "Polo",       "Volkswagen", 2016, 130_000,   600_000)
        );

        // 1. Фильтр: пробег < 50 000 км
        System.out.println("=== 1. Машины с пробегом < 50 000 км ===");
        List<Car> lowMileage = cars.stream()
                .filter(c -> c.getMileage() < 50_000)
                .collect(Collectors.toList());
        lowMileage.forEach(System.out::println);

        // 2. Сортировка по цене (убывание)
        System.out.println("\n=== 2. Отсортированы по цене (дорогие → дешёвые) ===");
        List<Car> sortedByPrice = lowMileage.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .collect(Collectors.toList());
        sortedByPrice.forEach(System.out::println);

        // 3. Топ-3 самые дорогие
        System.out.println("\n=== 3. Топ-3 самые дорогие (из отфильтрованных) ===");
        sortedByPrice.stream()
                .limit(3)
                .forEach(System.out::println);

        // 4. Средний пробег ВСЕХ машин (не только отфильтрованных)
        OptionalDouble avgMileage = cars.stream()
                .mapToDouble(Car::getMileage)
                .average();
        System.out.printf("%n=== 4. Средний пробег всех машин: %.0f км ===%n",
                avgMileage.orElse(0));

        // 5. Группировка по производителю
        System.out.println("\n=== 5. Группировка по производителю ===");
        Map<String, List<Car>> byManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));

        // Выводим в алфавитном порядке производителей
        new TreeMap<>(byManufacturer).forEach((manufacturer, list) -> {
            System.out.println("\n" + manufacturer + " (" + list.size() + " авто):");
            list.forEach(c -> System.out.println("  " + c));
        });
    }
}
