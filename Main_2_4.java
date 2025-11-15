/**
 * Класс для демонстрации работы с классами-оболочками в Java
 *
 * @author Ваше Имя
 * @version 1.0
 * @since 2024
 */
class WrapperClassesDemo {

    /**
     * Практика #1 - Демонстрация метода decode()
     * Показывает различные форматы чисел, которые понимает метод decode()
     */
    private static void practice1() {
        System.out.println("=== Практика #1 - Метод decode() ===");

        // Декодирование десятичных чисел
        Integer dec1 = Integer.decode("123");
        System.out.println("Integer.decode(\"123\") = " + dec1);

        // Декодирование восьмеричных чисел (начинаются с 0)
        Integer oct1 = Integer.decode("0123");
        System.out.println("Integer.decode(\"0123\") = " + oct1); // 83 в десятичной

        // Декодирование шестнадцатеричных чисел (начинаются с 0x или #)
        Integer hex1 = Integer.decode("0x1A");
        Integer hex2 = Integer.decode("#1A");
        System.out.println("Integer.decode(\"0x1A\") = " + hex1); // 26 в десятичной
        System.out.println("Integer.decode(\"#1A\") = " + hex2);  // 26 в десятичной

        // Декодирование отрицательных чисел
        Integer neg = Integer.decode("-123");
        System.out.println("Integer.decode(\"-123\") = " + neg);

        // Декодирование для других типов - ИСПРАВЛЕННАЯ ВЕРСИЯ
        try {
            Long longVal = Long.decode("0x1A"); // Убрали суффикс L
            System.out.println("Long.decode(\"0x1A\") = " + longVal);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка при декодировании: " + e.getMessage());
        }
    }

    /**
     * Практика #2 - Способы создания экземпляра класса Boolean
     * Демонстрирует все возможные способы создания объектов Boolean
     */
    private static void practice2() {
        System.out.println("\n=== Практика #2 - Создание Boolean ===");

        // 1. Конструктор (не рекомендуется к использованию)
        Boolean bool1 = new Boolean(true);
        Boolean bool2 = new Boolean("true");
        Boolean bool3 = new Boolean("false");
        Boolean bool4 = new Boolean("TRUE");

        // 2. Статический метод valueOf()
        Boolean bool5 = Boolean.valueOf(true);
        Boolean bool6 = Boolean.valueOf("true");
        Boolean bool7 = Boolean.valueOf("false");
        Boolean bool8 = Boolean.valueOf("TRUE");
        Boolean bool9 = Boolean.valueOf("anything"); // false

        // 3. Автоупаковка
        Boolean bool10 = true;
        Boolean bool11 = false;

        // 4. Статическое поле
        Boolean bool12 = Boolean.TRUE;
        Boolean bool13 = Boolean.FALSE;

        // 5. Метод parseBoolean()
        boolean primitive = Boolean.parseBoolean("true");
        Boolean bool14 = Boolean.valueOf(primitive);

        System.out.println("new Boolean(true): " + bool1);
        System.out.println("new Boolean(\"true\"): " + bool2);
        System.out.println("Boolean.valueOf(true): " + bool5);
        System.out.println("Boolean.valueOf(\"true\"): " + bool6);
        System.out.println("Автоупаковка true: " + bool10);
        System.out.println("Boolean.TRUE: " + bool12);
        System.out.println("Boolean.parseBoolean(\"true\"): " + primitive);
    }

    /**
     * Практика #3 - NullPointerException при автоупаковке/распаковке
     * Демонстрирует ситуацию, когда возникает исключение
     */
    private static void practice3() {
        System.out.println("\n=== Практика #3 - NullPointerException ===");

        // Создаем null ссылку на объект-оболочку
        Integer nullInteger = null;
        Boolean nullBoolean = null;
        Double nullDouble = null;

        try {
            // Попытка автораспаковки null значения
            int unboxedInt = nullInteger; // NullPointerException!
            System.out.println("Это не будет напечатано: " + unboxedInt);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException при автораспаковке Integer: " + e.getMessage());
        }

        try {
            // Попытка использовать null Boolean в условии
            boolean unboxedBool = nullBoolean; // NullPointerException!
            System.out.println("Это не будет напечатано: " + unboxedBool);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException при автораспаковке Boolean: " + e.getMessage());
        }

        try {
            // Арифметическая операция с null Double
            double result = nullDouble + 5.0; // NullPointerException!
            System.out.println("Это не будет напечатано: " + result);
        } catch (NullPointerException e) {
            System.out.println("NullPointerException при арифметике с Double: " + e.getMessage());
        }

        // Безопасные способы работы с потенциально null значениями
        Integer safeInteger = null;
        int safeValue = (safeInteger != null) ? safeInteger : 0;
        System.out.println("Безопасное значение: " + safeValue);
    }

    /**
     * Демонстрация автоупаковки и автораспаковки
     */
    private static void demonstrateBoxingUnboxing() {
        System.out.println("\n=== Автоупаковка и автораспаковка ===");

        // Автоупаковка (boxing)
        Integer boxedInt = 42;           // автоматически преобразуется в Integer.valueOf(42)
        Double boxedDouble = 3.14;       // автоматически преобразуется в Double.valueOf(3.14)
        Boolean boxedBoolean = true;     // автоматически преобразуется в Boolean.valueOf(true)

        // Автораспаковка (unboxing)
        int unboxedInt = boxedInt;       // автоматически преобразуется в boxedInt.intValue()
        double unboxedDouble = boxedDouble; // автоматически преобразуется в boxedDouble.doubleValue()
        boolean unboxedBoolean = boxedBoolean; // автоматически преобразуется в boxedBoolean.booleanValue()

        // Смешанные операции (автораспаковка + автоупаковка)
        Integer result = boxedInt + 10;  // boxedInt распаковывается, складывается с 10, результат упаковывается

        System.out.println("Автоупаковка: " + boxedInt + ", " + boxedDouble + ", " + boxedBoolean);
        System.out.println("Автораспаковка: " + unboxedInt + ", " + unboxedDouble + ", " + unboxedBoolean);
        System.out.println("Смешанная операция: " + result);
    }

    /**
     * Главный метод программы
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        practice1();
        practice2();
        practice3();
        demonstrateBoxingUnboxing();
    }
}