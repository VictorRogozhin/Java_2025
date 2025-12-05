//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
void main() {
    ScannerFileDemo demo = new ScannerFileDemo();

    // 1. Чтение из существующего файла (создадим временный файл)
    String testFile = "test_scanner.txt";
    createSampleFile(testFile);
    demo.readFromFile(testFile);
    deleteFile(testFile);

    // 2. Чтение разноплановых данных
    demo.readMixedDataFromFile("mixed_data.txt");

    // 3. Демонстрация методов Scanner
    demo.demonstrateScannerMethods();

    // 4. Чтение из консоли с помощью Scanner
    readFromConsole();
}

public static void createSampleFile(String filename) {
    try (java.io.PrintWriter writer = new java.io.PrintWriter(filename)) {
        writer.println("Привет, мир!");
        writer.println("Это пример файла для Scanner.");
        writer.println("Java Programming");
        writer.println("2024 год");
        writer.println("Scanner умеет читать построчно.");
    } catch (java.io.FileNotFoundException e) {
        System.out.println("Ошибка при создании файла: " + e.getMessage());
    }
}

public static void deleteFile(String filename) {
    new java.io.File(filename).delete();
}

public static void readFromConsole() {
    System.out.println("\n=== ЧТЕНИЕ ДАННЫХ ИЗ КОНСОЛИ ===");
    System.out.println("Введите несколько значений (строка, число, дробное число):");
    System.out.println("Для завершения введите 'exit'");

    Scanner consoleScanner = new Scanner(System.in);

    while (true) {
        System.out.print("> ");
        String input = consoleScanner.nextLine();

        if (input.equalsIgnoreCase("exit")) {
            System.out.println("Завершение работы с консолью.");
            break;
        }

        // Анализируем ввод
        Scanner lineScanner = new Scanner(input);
        System.out.println("Анализ ввода:");

        while (lineScanner.hasNext()) {
            if (lineScanner.hasNextInt()) {
                System.out.println("  Найдено целое число: " + lineScanner.nextInt());
            } else if (lineScanner.hasNextDouble()) {
                System.out.println("  Найдено дробное число: " + lineScanner.nextDouble());
            } else {
                System.out.println("  Найдена строка: " + lineScanner.next());
            }
        }
        lineScanner.close();
    }

    consoleScanner.close();
}
