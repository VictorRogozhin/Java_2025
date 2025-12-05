import java.util.Formatter;

public class FormatterDemo {

    public void demonstrateBasicSpecifiers() {
        System.out.println("=== ОСНОВНЫЕ СПЕЦИФИКАТОРЫ ФОРМАТА ===");

        // Создаем Formatter для вывода в консоль
        Formatter formatter = new Formatter(System.out);

        // 1. %s - строковое представление
        String name = "Иван";
        formatter.format("1. Имя: %s%n", name);

        // 2. %d - десятичное целое
        int age = 25;
        formatter.format("2. Возраст: %d лет%n", age);

        // 3. %f - десятичное с плавающей точкой
        double salary = 1234.5678;
        formatter.format("3. Зарплата: %.2f руб.%n", salary); // округление до 2 знаков

        // 4. %b - логическое значение
        boolean isActive = true;
        formatter.format("4. Активен: %b%n", isActive);

        // 5. %c - символьное представление
        char grade = 'A';
        formatter.format("5. Оценка: %c%n", grade);

        // 6. %e - экспоненциальное представление
        double largeNumber = 1234567.89;
        formatter.format("6. Большое число: %e%n", largeNumber);

        // 7. %h - хэшкод
        formatter.format("7. Хэшкод имени: %h%n", name);

        // 8. %% - знак процента
        double discount = 15.5;
        formatter.format("8. Скидка: %.1f%%%n", discount);

        formatter.close();
    }
}