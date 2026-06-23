import java.util.Random;

public class Task1_Arrays {
    public static void main(String[] args) {
        int currentYear = 2025;
        int[] years = new int[50];
        Random random = new Random();

        // 1. Создаём массив из 50 случайных годов (2000–2025)
        for (int i = 0; i < years.length; i++) {
            years[i] = 2000 + random.nextInt(26); // 2000..2025
        }

        System.out.println("=== Все машины ===");
        for (int i = 0; i < years.length; i++) {
            System.out.printf("Машина #%2d: %d год%n", i + 1, years[i]);
        }

        // 2. Машины, выпущенные после 2015 года
        System.out.println("\n=== Машины после 2015 года ===");
        int countAfter2015 = 0;
        for (int year : years) {
            if (year > 2015) {
                System.out.println("Год выпуска: " + year);
                countAfter2015++;
            }
        }
        System.out.println("Итого машин после 2015: " + countAfter2015);

        // 3. Средний возраст авто
        double totalAge = 0;
        for (int year : years) {
            totalAge += (currentYear - year);
        }
        double averageAge = totalAge / years.length;
        System.out.printf("%nСредний возраст авто: %.2f лет%n", averageAge);
    }
}
