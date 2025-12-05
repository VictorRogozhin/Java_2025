import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ScannerFileDemo {

    public void readFromFile(String filename) {
        System.out.println("=== ЧТЕНИЕ ДАННЫХ ИЗ ФАЙЛА С ПОМОЩЬЮ SCANNER ===");

        try (Scanner fileScanner = new Scanner(new File(filename))) {
            System.out.println("Содержимое файла " + filename + ":");

            // 1. Чтение файла построчно
            int lineNumber = 1;
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                System.out.println(lineNumber + ": " + line);
                lineNumber++;
            }

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + filename);
        }
    }

    public void readMixedDataFromFile(String filename) {
        System.out.println("\n=== ЧТЕНИЕ РАЗНОТИПНЫХ ДАННЫХ ИЗ ФАЙЛА ===");

        // Создаем тестовый файл с разными типами данных
        createTestFile(filename);

        try (Scanner fileScanner = new Scanner(new File(filename))) {
            System.out.println("Структура файла:");
            System.out.println("1. Целое число");
            System.out.println("2. Число с плавающей точкой");
            System.out.println("3. Строка");
            System.out.println("4. Логическое значение");
            System.out.println("5. Несколько чисел в одной строке");

            System.out.println("\nЧтение данных:");

            // Чтение целого числа
            if (fileScanner.hasNextInt()) {
                int number = fileScanner.nextInt();
                System.out.println("Целое число: " + number);
            }

            // Чтение числа с плавающей точкой
            if (fileScanner.hasNextDouble()) {
                double decimal = fileScanner.nextDouble();
                System.out.println("Число с плавающей точкой: " + decimal);
            }

            fileScanner.nextLine(); // Переход к следующей строке

            // Чтение строки
            if (fileScanner.hasNextLine()) {
                String text = fileScanner.nextLine();
                System.out.println("Строка: " + text);
            }

            // Чтение логического значения
            if (fileScanner.hasNextBoolean()) {
                boolean flag = fileScanner.nextBoolean();
                System.out.println("Логическое значение: " + flag);
            }

            fileScanner.nextLine(); // Переход к следующей строке

            // Чтение нескольких чисел из одной строки
            System.out.println("\nЧтение нескольких чисел из одной строки:");
            String numbersLine = fileScanner.nextLine();
            Scanner lineScanner = new Scanner(numbersLine);

            while (lineScanner.hasNext()) {
                if (lineScanner.hasNextInt()) {
                    int num = lineScanner.nextInt();
                    System.out.println("  Найдено число: " + num);
                } else {
                    // Если не число, пропускаем
                    lineScanner.next();
                }
            }
            lineScanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден: " + filename);
        }

        // Удаляем тестовый файл
        deleteTestFile(filename);
    }

    public void demonstrateScannerMethods() {
        System.out.println("\n=== ДОПОЛНИТЕЛЬНЫЕ МЕТОДЫ SCANNER ===");

        String testData = "Java 17 3.14 true Programming\nScanner Demo 2024";

        // Используем Scanner для чтения из строки
        try (Scanner scanner = new Scanner(testData)) {

            // Использование разделителя
            scanner.useDelimiter("\\s+"); // Разделитель - пробелы

            System.out.println("Чтение данных с разными методами:");

            // hasNext() и next()
            while (scanner.hasNext()) {
                if (scanner.hasNextInt()) {
                    int i = scanner.nextInt();
                    System.out.println("Целое число: " + i);
                } else if (scanner.hasNextDouble()) {
                    double d = scanner.nextDouble();
                    System.out.println("Дробное число: " + d);
                } else if (scanner.hasNextBoolean()) {
                    boolean b = scanner.nextBoolean();
                    System.out.println("Логическое значение: " + b);
                } else {
                    String s = scanner.next();
                    System.out.println("Строка: " + s);
                }
            }
        }
    }

    private void createTestFile(String filename) {
        try (java.io.PrintWriter writer = new java.io.PrintWriter(filename)) {
            writer.println("42");
            writer.println("3.14159");
            writer.println("Пример строки");
            writer.println("true");
            writer.println("100 200 300 400");
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка при создании файла: " + e.getMessage());
        }
    }

    private void deleteTestFile(String filename) {
        new File(filename).delete();
    }
}