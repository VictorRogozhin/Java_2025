/**
 * @author Viktor
 * @version 1.0
 * @since 2024
 */
class LoopsDemo {

    /**
     * Практика #1 - Демонстрация бесконечных циклов
     */
    private static void practice1() {
        System.out.println("=== Практика #1 - Бесконечные циклы ===");

        // 1. Бесконечный цикл while
        System.out.println("Бесконечный цикл while:");
        int count = 0;
        while (true) { // Всегда истинное условие
            count++;
            System.out.println("Итерация " + count);
            if (count >= 3) { // Условие выхода для демонстрации
                System.out.println("Выход из бесконечного цикла while");
                break;
            }
        }

        // 2. Бесконечный цикл do-while
        System.out.println("\nБесконечный цикл do-while:");
        count = 0;
        do {
            count++;
            System.out.println("Итерация " + count);
            if (count >= 3) { // Условие выхода для демонстрации
                System.out.println("Выход из бесконечного цикла do-while");
                break;
            }
        } while (true); // Всегда истинное условие

        // 3. Бесконечный цикл for
        System.out.println("\nБесконечный цикл for:");
        count = 0;
        for (;;) { // Отсутствие условия
            count++;
            System.out.println("Итерация " + count);
            if (count >= 3) { // Условие выхода для демонстрации
                System.out.println("Выход из бесконечного цикла for");
                break;
            }
        }
    }

    /**
     * Практика #2 - Демонстрация операторов break и continue
     */
    private static void practice2() {
        System.out.println("\n=== Практика #2 - Break и Continue ===");

        // Пример с break
        System.out.println("Пример с break:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Найдено число 5 - выход из цикла");
                break; // Выход из цикла при i == 5
            }
            System.out.println("Текущее число: " + i);
        }

        // Пример с continue
        System.out.println("\nПример с continue:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) { // Пропускаем четные числа
                continue; // Переход к следующей итерации
            }
            System.out.println("Нечетное число: " + i);
        }

        // Комбинированный пример
        System.out.println("\nКомбинированный пример:");
        int sum = 0;
        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) {
                continue; // Пропускаем числа, кратные 3
            }
            if (sum > 50) {
                break; // Выход, если сумма превысила 50
            }
            sum += i;
            System.out.println("Добавлено число " + i + ", сумма: " + sum);
        }
    }

    /**
     * Демонстрация циклов for для массивов и коллекций
     */
    private static void demonstrateForEach() {
        System.out.println("\n=== Цикл for для массивов и коллекций ===");

        // Цикл for для массива
        int[] numbers = {1, 3, 5, 7, 9, 11, 13};
        System.out.print("Элементы массива: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println();

        // Цикл for для коллекции
        java.util.List<String> fruits = java.util.Arrays.asList("Яблоко", "Банан", "Апельсин", "Груша");
        System.out.print("Фрукты: ");
        for (String fruit : fruits) {
            System.out.print(fruit + " ");
        }
        System.out.println();

        // Демонстрация невозможности изменения элементов
        System.out.println("\nПопытка изменить элементы массива:");
        int[] arr = {1, 2, 3, 4, 5};
        System.out.print("Исходный массив: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        // Попытка изменить элементы (не сработает)
        for (int num : arr) {
            num = num * 2; // Изменяется только локальная копия
        }

        System.out.print("\nПосле попытки изменения: ");
        for (int num : arr) {
            System.out.print(num + " "); // Массив не изменился
        }

        // Правильный способ изменения массива
        System.out.print("\nПравильное изменение массива: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr[i] * 2; // Изменяем через индекс
        }
        for (int num : arr) {
            System.out.print(num + " "); // Теперь массив изменился
        }
        System.out.println();
    }

    /**
     * Дополнительные примеры циклов
     */
    private static void additionalExamples() {
        System.out.println("\n=== Дополнительные примеры ===");

        // Цикл for с несколькими переменными
        System.out.println("Цикл for с несколькими переменными:");
        for (int i = 0, j = 10; i <= 10; i++, j--) {
            System.out.println("i = " + i + ", j = " + j);
        }

        // Вложенные циклы
        System.out.println("\nВложенные циклы (таблица умножения):");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i + "×" + j + "=" + (i * j) + "\t");
            }
            System.out.println();
        }
    }

    /**
     * Главный метод программы
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        practice1(); // Бесконечные циклы
        practice2(); // Break и continue
        demonstrateForEach(); // Цикл for для массивов и коллекций
        additionalExamples(); // Дополнительные примеры
    }
}