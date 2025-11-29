public class Main {
    public static void main(String[] args) {
        // Демонстрация основных спецификаторов
        FormatterDemo formatterDemo = new FormatterDemo();
        formatterDemo.demonstrateBasicSpecifiers();

        // Демонстрация спецификаторов даты и времени
        DateTimeFormatterDemo dateTimeDemo = new DateTimeFormatterDemo();
        dateTimeDemo.demonstrateTimeSpecifiers();

        // Дополнительные примеры форматирования
        demonstrateAdditionalFormatting();
    }

    public static void demonstrateAdditionalFormatting() {
        System.out.println("\n=== ДОПОЛНИТЕЛЬНЫЕ ПРИМЕРЫ ===");

        // Форматирование с выравниванием и шириной
        System.out.printf("%-15s %-10s %-10s%n", "Имя", "Возраст", "Зарплата");
        System.out.printf("%-15s %-10d %-10.2f%n", "Иван", 25, 50000.555);
        System.out.printf("%-15s %-10d %-10.2f%n", "Мария", 30, 75000.0);
        System.out.printf("%-15s %-10d %-10.2f%n", "Петр", 28, 60000.789);

        // Форматирование чисел с разными параметрами
        System.out.printf("\nЧисло с разделителями: %,d%n", 1000000);
        System.out.printf("Процент: %.1f%%%n", 85.5);
        System.out.printf("Научный формат: %.3e%n", 0.000123456);
    }
}