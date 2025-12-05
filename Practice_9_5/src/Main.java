//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    AgeValidator validator = new AgeValidator();

    System.out.println("=== ПРИМЕР СОБСТВЕННОГО ИСКЛЮЧЕНИЯ ===");

    // Тестируем валидацию возраста
    int[] testAges = {25, -5, 180, 0, -10};

    for (int age : testAges) {
        try {
            validator.validateAge(age);
        } catch (NegativeAgeException e) {
            System.out.println("Ошибка: " + e.getMessage());
            // Можно получить дополнительную информацию
            System.out.println("   Тип исключения: " + e.getClass().getName());
            System.out.println("   ---");
        }
    }

    // Демонстрация разных конструкторов
    validator.demonstrateConstructors();

    // Пример с вложенными исключениями
    demonstrateChainedExceptions();
}

public static void demonstrateChainedExceptions() {
    System.out.println("\n=== ЦЕПОЧКИ ИСКЛЮЧЕНИЙ ===");

    try {
        // Создаем цепочку исключений
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            // Обертываем в наше собственное исключение
            throw new NegativeAgeException("Ошибка при вычислении возраста", e);
        }
    } catch (NegativeAgeException e) {
        System.out.println("Основное исключение: " + e.getMessage());
        System.out.println("Причина (вложенное исключение): " + e.getCause().getMessage());
        System.out.println("Тип причины: " + e.getCause().getClass().getSimpleName());

        // Можно распечатать весь стек вызовов
        System.out.println("\nПолный стек вызовов:");
        e.printStackTrace();
    }
}
