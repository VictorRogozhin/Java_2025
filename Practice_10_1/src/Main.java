//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Демонстрация InputStream
    InputStreamDemo inputDemo = new InputStreamDemo();
    inputDemo.demonstrateReadMethod();
    inputDemo.demonstrateReadByteArray();

    // Демонстрация OutputStream
    OutputStreamDemo outputDemo = new OutputStreamDemo();
    outputDemo.demonstrateWriteMethod();
    outputDemo.demonstrateWriteByteArray();

    // Дополнительный пример: копирование файла
    System.out.println("\n=== ПРИМЕР КОПИРОВАНИЯ ФАЙЛА ===");
    copyFileUsingStreams();
}

public static void copyFileUsingStreams() {
    String sourceFile = "source.txt";
    String destinationFile = "destination.txt";

    // Создаем исходный файл
    try (java.io.FileOutputStream fos = new java.io.FileOutputStream(sourceFile)) {
        fos.write("This is test data for copying\n".getBytes());
        fos.write("Line 2 of the file\n".getBytes());
        fos.write("Line 3 of the file".getBytes());
    } catch (java.io.IOException e) {
        System.out.println("Ошибка при создании файла: " + e.getMessage());
        return;
    }

    // Копируем файл
    try (java.io.FileInputStream fis = new java.io.FileInputStream(sourceFile);
         java.io.FileOutputStream fos = new java.io.FileOutputStream(destinationFile)) {

        byte[] buffer = new byte[1024];
        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {
            fos.write(buffer, 0, bytesRead);
        }

        System.out.println("Файл успешно скопирован из " + sourceFile + " в " + destinationFile);

    } catch (java.io.IOException e) {
        System.out.println("Ошибка при копировании: " + e.getMessage());
    }

    // Удаляем временные файлы
    new java.io.File(sourceFile).delete();
    new java.io.File(destinationFile).delete();
}