public class StringBuilderDemo {

    public void demonstrateStringBuilderMethods() {
        // 1. Конструкторы StringBuilder
        StringBuilder sb1 = new StringBuilder(); // пустой
        StringBuilder sb2 = new StringBuilder("Hello"); // с начальной строкой
        StringBuilder sb3 = new StringBuilder(50); // с начальной емкостью

        System.out.println("1. Конструкторы StringBuilder:");
        System.out.println("   sb1 (пустой): " + sb1);
        System.out.println("   sb2 (с строкой): " + sb2);
        System.out.println("   sb3 (емкость 50): " + sb3);

        // 2. append() - добавление в конец
        sb1.append("Java");
        sb1.append(" ");
        sb1.append(2024);
        System.out.println("\n2. append(): " + sb1);

        // 3. insert() - вставка в указанную позицию
        sb2.insert(5, " World");
        System.out.println("3. insert(): " + sb2);

        // 4. delete() - удаление части строки
        sb2.delete(5, 11);
        System.out.println("4. delete(): " + sb2);

        // 5. deleteCharAt() - удаление одного символа
        sb2.deleteCharAt(4);
        System.out.println("5. deleteCharAt(): " + sb2);

        // 6. replace() - замена части строки
        sb2.replace(0, 4, "Hi");
        System.out.println("6. replace(): " + sb2);

        // 7. reverse() - обратный порядок символов
        StringBuilder reversed = new StringBuilder("Java").reverse();
        System.out.println("7. reverse(): " + reversed);

        // 8. capacity() и length() - емкость и длина
        System.out.println("8. capacity(): " + sb3.capacity() + ", length(): " + sb3.length());

        // 9. setLength() - установка новой длины
        sb3.append("Hello World");
        sb3.setLength(5);
        System.out.println("9. setLength(): " + sb3);

        // 10. charAt() и setCharAt() - работа с символами
        sb3.setCharAt(0, 'h');
        System.out.println("10. setCharAt(): " + sb3);
        System.out.println("    charAt(1): " + sb3.charAt(1));

        // 11. substring() - получение подстроки
        String sub = sb3.substring(1, 3);
        System.out.println("11. substring(1,3): " + sub);

        // 12. indexOf() - поиск подстроки
        int index = sb3.indexOf("ell");
        System.out.println("12. indexOf('ell'): " + index);
    }
}