/**
 * Демонстрация использования оператора switch с разными типами
 *
 * @author Ваше Имя
 * @version 1.0
 * @since 2024
 */
class SwitchDemo {

    /**
     * Практика #1 - Демонстрация всех возможных типов для switch
     */
    public static void practice1() {
        System.out.println("=== Практика #1 - Типы для switch ===");

        // 1. Целочисленные типы: byte, short, int, char
        byte byteValue = 1;
        switch(byteValue) {
            case 1: System.out.println("byte case 1"); break;
            case 2: System.out.println("byte case 2"); break;
        }

        short shortValue = 2;
        switch(shortValue) {
            case 1: System.out.println("short case 1"); break;
            case 2: System.out.println("short case 2"); break;
        }

        int intValue = 3;
        switch(intValue) {
            case 1: System.out.println("int case 1"); break;
            case 2: System.out.println("int case 2"); break;
            case 3: System.out.println("int case 3"); break;
        }

        char charValue = 'A';
        switch(charValue) {
            case 'A': System.out.println("char case A"); break;
            case 'B': System.out.println("char case B"); break;
        }

        // 2. Классы-оболочки: Byte, Short, Integer, Character
        Integer integerValue = 1;
        switch(integerValue) {
            case 1: System.out.println("Integer case 1"); break;
            case 2: System.out.println("Integer case 2"); break;
        }

        Character characterValue = 'X';
        switch(characterValue) {
            case 'X': System.out.println("Character case X"); break;
            case 'Y': System.out.println("Character case Y"); break;
        }

        // 3. String (начиная с Java 7)
        String stringValue = "hello";
        switch(stringValue) {
            case "hello": System.out.println("String case hello"); break;
            case "world": System.out.println("String case world"); break;
        }

        // 4. Enum
        Day day = Day.MONDAY;
        switch(day) {
            case MONDAY: System.out.println("Enum case MONDAY"); break;
            case TUESDAY: System.out.println("Enum case TUESDAY"); break;
        }
    }

    /**
     * Демонстрация новых возможностей switch (Java 14+)
     */
    public static void modernSwitch() {
        System.out.println("\n=== Современный switch (Java 14+) ===");

        int value = 2;

        // Switch expression с возвратом значения
        String result = switch(value) {
            case 1 -> "Один";
            case 2 -> "Два";
            case 3 -> "Три";
            default -> "Другое";
        };
        System.out.println("Результат: " + result);

        // Switch с блоком кода в case
        int number = 5;
        String description = switch(number) {
            case 1, 3, 5, 7, 9 -> {
                System.out.println("Нечетное число");
                yield "Нечетное";
            }
            case 2, 4, 6, 8, 10 -> {
                System.out.println("Четное число");
                yield "Четное";
            }
            default -> "Вне диапазона";
        };
        System.out.println("Описание: " + description);
    }

    /**
     * Перечисление для демонстрации работы с enum в switch
     */
    enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    /**
     * Главный метод программы
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        practice1();
        modernSwitch();
    }
}