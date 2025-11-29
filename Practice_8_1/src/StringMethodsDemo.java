public class StringMethodsDemo {

    public void demonstrateStringMethods() {
        String text = " Hello, Java World! ";
        String anotherText = "HELLO, JAVA WORLD!";
        String email = "user@example.com";

        // 1. length() - возвращает длину строки
        System.out.println("1. Длина строки: " + text.length());

        // 2. trim() - удаляет пробелы в начале и конце строки
        String trimmed = text.trim();
        System.out.println("2. trim(): '" + text + "' -> '" + trimmed + "'");

        // 3. toUpperCase() и toLowerCase() - преобразование регистра
        System.out.println("3. toUpperCase(): " + text.toUpperCase());
        System.out.println("   toLowerCase(): " + text.toLowerCase());

        // 4. equals() и equalsIgnoreCase() - сравнение строк
        System.out.println("4. equals(): " + text.equals(anotherText));
        System.out.println("   equalsIgnoreCase(): " + text.equalsIgnoreCase(anotherText));

        // 5. contains() - проверка наличия подстроки
        System.out.println("5. contains('Java'): " + text.contains("Java"));

        // 6. substring() - извлечение подстроки
        System.out.println("6. substring(8, 12): " + text.substring(8, 12));

        // 7. replace() - замена символов/подстрок
        System.out.println("7. replace('l', 'L'): " + text.replace('l', 'L'));

        // 8. split() - разделение строки на массив
        String[] parts = email.split("@");
        System.out.println("8. split('@'): " + parts[0] + " | " + parts[1]);

        // 9. startsWith() и endsWith() - проверка начала/окончания
        System.out.println("9. startsWith(' Hello'): " + text.startsWith(" Hello"));
        System.out.println("   endsWith('! '): " + text.endsWith("! "));

        // 10. charAt() и indexOf() - работа с символами
        System.out.println("10. charAt(3): " + text.charAt(3));
        System.out.println("    indexOf('Java'): " + text.indexOf("Java"));
    }
}