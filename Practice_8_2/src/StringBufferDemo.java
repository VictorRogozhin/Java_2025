public class StringBufferDemo {

    public void demonstrateStringBufferMethods() {
        // 1. Конструкторы StringBuffer
        StringBuffer sbf1 = new StringBuffer(); // пустой
        StringBuffer sbf2 = new StringBuffer("Hello"); // с начальной строкой
        StringBuffer sbf3 = new StringBuffer(50); // с начальной емкостью

        System.out.println("1. Конструкторы StringBuffer:");
        System.out.println("   sbf1 (пустой): " + sbf1);
        System.out.println("   sbf2 (с строкой): " + sbf2);
        System.out.println("   sbf3 (емкость 50): " + sbf3);

        // 2. append() - добавление в конец
        sbf1.append("Java");
        sbf1.append(" ");
        sbf1.append(2024);
        System.out.println("\n2. append(): " + sbf1);

        // 3. insert() - вставка в указанную позицию
        sbf2.insert(5, " World");
        System.out.println("3. insert(): " + sbf2);

        // 4. delete() - удаление части строки
        sbf2.delete(5, 11);
        System.out.println("4. delete(): " + sbf2);

        // 5. deleteCharAt() - удаление одного символа
        sbf2.deleteCharAt(4);
        System.out.println("5. deleteCharAt(): " + sbf2);

        // 6. replace() - замена части строки
        sbf2.replace(0, 4, "Hi");
        System.out.println("6. replace(): " + sbf2);

        // 7. reverse() - обратный порядок символов
        StringBuffer reversed = new StringBuffer("Java").reverse();
        System.out.println("7. reverse(): " + reversed);

        // 8. capacity() и length() - емкость и длина
        System.out.println("8. capacity(): " + sbf3.capacity() + ", length(): " + sbf3.length());

        // 9. setLength() - установка новой длины
        sbf3.append("Hello World");
        sbf3.setLength(5);
        System.out.println("9. setLength(): " + sbf3);

        // 10. charAt() и setCharAt() - работа с символами
        sbf3.setCharAt(0, 'h');
        System.out.println("10. setCharAt(): " + sbf3);
        System.out.println("    charAt(1): " + sbf3.charAt(1));

        // 11. substring() - получение подстроки
        String sub = sbf3.substring(1, 3);
        System.out.println("11. substring(1,3): " + sub);

        // 12. indexOf() - поиск подстроки
        int index = sbf3.indexOf("ell");
        System.out.println("12. indexOf('ell'): " + index);
    }
}