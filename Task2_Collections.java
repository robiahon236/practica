import java.util.*;

public class Task2_Collections {
    public static void main(String[] args) {
        // 1. Список моделей с дубликатами
        List<String> models = new ArrayList<>(Arrays.asList(
                "Toyota Camry",
                "BMW X5",
                "Tesla Model 3",
                "Mercedes C-Class",
                "Toyota Camry",       // дубликат
                "Audi A4",
                "Tesla Model S",
                "BMW X5",             // дубликат
                "Honda Civic",
                "Tesla Model Y",
                "Ford Mustang",
                "Audi A4",            // дубликат
                "Volkswagen Passat",
                "Toyota Camry"        // дубликат
        ));

        System.out.println("=== Исходный список (с дубликатами) ===");
        models.forEach(System.out::println);

        // 2. Удаляем дубликаты через LinkedHashSet (сохраняет порядок),
        //    затем сортируем в обратном алфавитном порядке, выводим, сохраняем в Set
        List<String> unique = new ArrayList<>(new LinkedHashSet<>(models));
        unique.sort(Comparator.reverseOrder());

        System.out.println("\n=== Без дубликатов, сортировка Z→A ===");
        unique.forEach(System.out::println);

        Set<String> modelSet = new LinkedHashSet<>(unique);
        System.out.println("\nСохранено в Set: " + modelSet);

        // 3. Замена моделей, содержащих "Tesla", на "ELECTRO_CAR"
        System.out.println("\n=== После замены Tesla → ELECTRO_CAR ===");
        Set<String> resultSet = new LinkedHashSet<>();
        for (String model : modelSet) {
            if (model.contains("Tesla")) {
                resultSet.add("ELECTRO_CAR");
            } else {
                resultSet.add(model);
            }
        }
        resultSet.forEach(System.out::println);
    }
}
