import java.io.FileInputStream;
import java.io.IOException;

public class InputStreamDemo {

    public void demonstrateReadMethod() {
        System.out.println("=== ДЕМОНСТРАЦИЯ МЕТОДА read() ДЛЯ FileInputStream ===");

        String filename = "test_input.txt";

        // Создаем тестовый файл
        createTestFile(filename);

        try (FileInputStream fis = new FileInputStream(filename)) {
            System.out.println("Чтение файла побайтно:");

            int byteData;
            int byteCount = 0;

            // Чтение одного байта за раз
            while ((byteData = fis.read()) != -1) {
                System.out.printf("Байт %d: значение = %d, символ = '%c'%n",
                        byteCount, byteData, (char) byteData);
                byteCount++;
            }

            System.out.println("\nВсего прочитано байт: " + byteCount);

        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }

        // Удаляем тестовый файл
        deleteTestFile(filename);
    }

    public void demonstrateReadByteArray() {
        System.out.println("\n=== ДЕМОНСТРАЦИЯ read(byte[]) ДЛЯ FileInputStream ===");

        String filename = "test_input2.txt";
        createTestFile(filename, "Java InputStream Demo");

        try (FileInputStream fis = new FileInputStream(filename)) {
            byte[] buffer = new byte[10];
            int bytesRead;
            int totalBytes = 0;

            System.out.println("Чтение файла блоками по 10 байт:");

            while ((bytesRead = fis.read(buffer)) != -1) {
                System.out.printf("Прочитано %d байт: ", bytesRead);
                for (int i = 0; i < bytesRead; i++) {
                    System.out.print((char) buffer[i]);
                }
                System.out.println();
                totalBytes += bytesRead;
            }

            System.out.println("Всего прочитано байт: " + totalBytes);

        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }

        deleteTestFile(filename);
    }

    private void createTestFile(String filename) {
        createTestFile(filename, "Hello InputStream!");
    }

    private void createTestFile(String filename, String content) {
        try (java.io.FileOutputStream fos = new java.io.FileOutputStream(filename)) {
            fos.write(content.getBytes());
        } catch (IOException e) {
            System.out.println("Ошибка при создании тестового файла: " + e.getMessage());
        }
    }

    private void deleteTestFile(String filename) {
        new java.io.File(filename).delete();
    }
}