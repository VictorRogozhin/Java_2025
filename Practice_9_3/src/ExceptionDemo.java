import java.io.*;
import java.util.*;

public class ExceptionDemo {

    // 1. Пример: несколько исключений обрабатываются одинаковым образом (Java 7+)
    public void demonstrateMultiCatchSameHandling() {
        System.out.println("=== ОДИНАКОВАЯ ОБРАБОТКА РАЗНЫХ ИСКЛЮЧЕНИЙ ===");

        String[] data = {"10", "0", "abc", "5"};

        for (int i = 0; i <= data.length; i++) { // Намеренно выходим за границы
            try {
                int number = Integer.parseInt(data[i]);
                int result = 100 / number;
                System.out.println("Результат для элемента " + i + ": " + result);

            } catch (NumberFormatException | ArithmeticException e) {
                // Одинаковая обработка для двух разных исключений
                System.out.println("Ошибка при обработке элемента " + i +
                        ": " + e.getClass().getSimpleName());
                System.out.println("Сообщение: " + e.getMessage());
                System.out.println("---");
            } catch (ArrayIndexOutOfBoundsException e) {
                // Отдельная обработка для другого исключения
                System.out.println("Выход за границы массива: " + e.getMessage());
            }
        }
    }

    // 2. Пример: иерархия исключений
    public void demonstrateExceptionHierarchy() {
        System.out.println("\n=== ИЕРАРХИЯ ИСКЛЮЧЕНИЙ ===");

        // Генерируем исключения разных уровней
        try {
            // Раскомментируйте разные строки для демонстрации

            // throw new SpecificException("Самое конкретное исключение");
            // throw new MiddleException("Промежуточное исключение");
            throw new BaseException("Базовое исключение");

        } catch (SpecificException e) {
            System.out.println("Поймано SpecificException: " + e.getMessage());
        } catch (MiddleException e) {
            System.out.println("Поймано MiddleException: " + e.getMessage());
        } catch (BaseException e) {
            System.out.println("Поймано BaseException: " + e.getMessage());
        }

        // Важный момент: порядок catch имеет значение!
        System.out.println("\n=== НЕПРАВИЛЬНЫЙ ПОРЯДОК CATCH ===");
        try {
            throw new SpecificException("Конкретное исключение");

        } catch (BaseException e) { // Базовый класс ловит все!
            System.out.println("Поймано BaseException: " + e.getMessage());
        }
        // Этот блок никогда не выполнится:
        // catch (SpecificException e) {
        //     System.out.println("Этот код недостижим!");
        // }
    }

    // 3. Пример: демонстрация проблемы с multi-catch и иерархией
    public void demonstrateMultiCatchProblem() {
        System.out.println("\n=== ПРОБЛЕМА С ИЕРАРХИЕЙ В MULTI-CATCH ===");

        System.out.println("Комментарий: Код выше закомментирован, так как вызывает ошибку компиляции.");
        System.out.println("Исключения в multi-catch не могут находиться в одной иерархии.");
        System.out.println("SpecificException является подклассом BaseException, поэтому компилятор не позволяет их объединять в одном multi-catch.");

        // ПРАВИЛЬНЫЙ ВАРИАНТ 1: ловим только базовое исключение
        System.out.println("\nПРАВИЛЬНЫЙ ВАРИАНТ 1: ловим только BaseException");
        try {
            throw new SpecificException("Тестовое исключение");
        } catch (BaseException e) {
            System.out.println("Поймано BaseException: " + e.getMessage());
        }

        // ПРАВИЛЬНЫЙ ВАРИАНТ 2: раздельные catch-блоки
        System.out.println("\nПРАВИЛЬНЫЙ ВАРИАНТ 2: раздельные catch-блоки");
        try {
            throw new SpecificException("Тестовое исключение");
        } catch (SpecificException e) {
            System.out.println("Поймано SpecificException: " + e.getMessage());
        } catch (BaseException e) {
            System.out.println("Поймано BaseException: " + e.getMessage());
        }
    }

    // 4. Пример с try-catch-finally
    public void demonstrateTryCatchFinally() {
        System.out.println("\n=== TRY-CATCH-FINALLY С РАЗНЫМИ СЦЕНАРИЯМИ ===");

        System.out.println("Сценарий 1: Исключение возникает и обрабатывается");
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Исключение обработано: " + e.getMessage());
        } finally {
            System.out.println("Finally выполнен (сценарий 1)");
        }

        System.out.println("\nСценарий 2: Использование final в catch");
        try {
            int result = 10 / 0;
        } catch (final ArithmeticException e) {
            System.out.println("Исключение обработано: " + e.getMessage());
            // e = new ArithmeticException(); // ОШИБКА: нельзя переопределить final переменную
        } finally {
            System.out.println("Finally выполнен (сценарий 2)");
        }
    }
}