import java.util.*;

public class Task3_EqualsHashCode {

    static class Car implements Comparable<Car> {
        private String vin;
        private String model;
        private String manufacturer;
        private int year;
        private double mileage;   // км
        private double price;     // руб / любая валюта

        public Car(String vin, String model, String manufacturer,
                   int year, double mileage, double price) {
            this.vin = vin;
            this.model = model;
            this.manufacturer = manufacturer;
            this.year = year;
            this.mileage = mileage;
            this.price = price;
        }

        // Геттеры
        public String getVin()          { return vin; }
        public String getModel()        { return model; }
        public String getManufacturer() { return manufacturer; }
        public int    getYear()         { return year; }
        public double getMileage()      { return mileage; }
        public double getPrice()        { return price; }

        // Две машины равны, если совпадают VIN
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof Car)) return false;
            Car other = (Car) o;
            return Objects.equals(this.vin, other.vin);
        }

        @Override
        public int hashCode() {
            return Objects.hash(vin);
        }

        // Сортировка: от новых к старым (убывание года)
        @Override
        public int compareTo(Car other) {
            return Integer.compare(other.year, this.year); // новее → выше
        }

        @Override
        public String toString() {
            return String.format("Car{VIN='%s', model='%s', manufacturer='%s', " +
                            "year=%d, mileage=%.0f км, price=%.0f}",
                    vin, model, manufacturer, year, mileage, price);
        }
    }

    public static void main(String[] args) {
        Car c1 = new Car("VIN001", "Camry",   "Toyota",  2022, 30000, 2_500_000);
        Car c2 = new Car("VIN002", "X5",      "BMW",     2020, 45000, 5_000_000);
        Car c3 = new Car("VIN003", "A4",      "Audi",    2019, 60000, 3_200_000);
        Car c4 = new Car("VIN001", "Camry",   "Toyota",  2022, 30000, 2_500_000); // дубликат VIN001
        Car c5 = new Car("VIN004", "Model 3", "Tesla",   2023, 15000, 4_000_000);
        Car c6 = new Car("VIN002", "X5",      "BMW",     2020, 45000, 5_000_000); // дубликат VIN002

        // HashSet не должен принять дубликаты
        HashSet<Car> carSet = new HashSet<>();
        carSet.add(c1);
        carSet.add(c2);
        carSet.add(c3);
        carSet.add(c4); // дубликат — не добавится
        carSet.add(c5);
        carSet.add(c6); // дубликат — не добавится

        System.out.println("=== HashSet (ожидаем 4 уникальных машины) ===");
        System.out.println("Размер множества: " + carSet.size());
        carSet.forEach(System.out::println);

        // Сортировка по году (от новых к старым)
        List<Car> sorted = new ArrayList<>(carSet);
        Collections.sort(sorted);

        System.out.println("\n=== Отсортированы по году (новые → старые) ===");
        sorted.forEach(System.out::println);

        // Проверка equals вручную
        System.out.println("\n=== Проверка equals ===");
        System.out.println("c1.equals(c4) [одинаковый VIN]: " + c1.equals(c4)); // true
        System.out.println("c1.equals(c2) [разный VIN]:    " + c1.equals(c2)); // false
        System.out.println("c1.hashCode() == c4.hashCode(): " + (c1.hashCode() == c4.hashCode())); // true
    }
}
