//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ExceptionDemo demo = new ExceptionDemo();

    System.out.println("=== ДЕМОНСТРАЦИЯ ИСКЛЮЧЕНИЙ ===");

    // 1. ArithmeticException
    demo.demonstrateArithmeticException();

    // 2. ArrayIndexOutOfBoundsException
    demo.demonstrateArrayIndexException();

    // 3. IllegalArgumentException
    demo.demonstrateIllegalArgumentException(-5); // Некорректный возраст
    demo.demonstrateIllegalArgumentException(25); // Корректный возраст

    // 4. ClassCastException
    demo.demonstrateClassCastException();

    // 5. NullPointerException
    demo.demonstrateNullPointerException();

    // 6. Пользовательское исключение
    demo.demonstrateCustomException();

    // 7. Множественная обработка исключений (Java 7+)
    demonstrateMultiCatch();
}

public static void demonstrateMultiCatch() {
    System.out.println("\n7. Множественная обработка исключений:");
    String[] data = {"10", "0", "abc", null};

    for (int i = 0; i < data.length; i++) {
        try {
            // Может вызвать несколько типов исключений
            int value = Integer.parseInt(data[i]);
            int result = 100 / value;
            System.out.println("   Результат: " + result);
        } catch (NumberFormatException | ArithmeticException | NullPointerException e) {
            System.out.println("   Ошибка при обработке элемента " + i + ": " + e.getClass().getSimpleName());
        }
    }
}
