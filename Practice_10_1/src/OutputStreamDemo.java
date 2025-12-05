import java.io.FileOutputStream;
import java.io.IOException;

public class OutputStreamDemo {

    public void demonstrateWriteMethod() {
        System.out.println("\n=== ДЕМОНСТРАЦИЯ МЕТОДА write(int) ДЛЯ FileOutputStream ===");

        String filename = "test_output.txt";

        try (FileOutputStream fos = new FileOutputStream(filename)) {
            System.out.println("Запись данных в файл побайтно:");

            // Запись одного байта (символа)
            fos.write(74);  // 'J'
            fos.write(97);  // 'a'
            fos.write(118); // 'v'
            fos.write(97);  // 'a'

            System.out.println("Записано 4 байта в файл: " + filename);

            // Добавляем перевод строки
            fos.write(10); // '\n' - перевод строки

            // Запись строки побайтно
            String text = "OutputStream Example";
            for (int i = 0; i < text.length(); i++) {
                fos.write(text.charAt(i));
            }

            System.out.println("Дополнительная строка записана");

            // Проверяем содержимое файла
            System.out.println("\nСодержимое файла:");
            printFileContents(filename);

        } catch (IOException e) {
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }

        // Удаляем тестовый файл
        new java.io.File(filename).delete();
    }

    public void demonstrateWriteByteArray() {
        System.out.println("\n=== ДЕМОНСТРАЦИЯ write(byte[]) ДЛЯ FileOutputStream ===");

        String filename = "test_output2.txt";

        try (FileOutputStream fos = new FileOutputStream(filename)) {
            System.out.println("Запись массива байтов в файл:");

            // Создаем массив байтов
            byte[] data = "Hello OutputStream!".getBytes();

            // Записываем весь массив
            fos.write(data);
            System.out.println("Записан массив из " + data.length + " байт");

            // Записываем часть массива
            byte[] partialData = "Partial write".getBytes();
            fos.write(partialData, 0, 7); // Записываем первые 7 байт
            fos.write(10); // Добавляем перевод строки

            System.out.println("\nСодержимое файла:");
            printFileContents(filename);

        } catch (IOException e) {
            System.out.println("Ошибка при записи в файл: " + e.getMessage());
        }

        new java.io.File(filename).delete();
    }

    private void printFileContents(String filename) {
        try (java.io.FileInputStream fis = new java.io.FileInputStream(filename)) {
            int byteData;
            while ((byteData = fis.read()) != -1) {
                System.out.print((char) byteData);
            }
            System.out.println();
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }
}