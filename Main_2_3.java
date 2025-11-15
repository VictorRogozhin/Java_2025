/**
 * Класс для демонстрации работы операторов в Java
 *
 * @author Ваше Имя
 * @version 1.0
 * @since 2024
 */
class OperatorsDemo {

    /**
     * Практика #1 - Демонстрация работы операторов с базовыми типами и строками
     */
    private static void practice1() {
        System.out.println("=== Практика #1 - Операторы ===");

        // Базовые типы для демонстрации
        int a = 10, b = 3;
        double x = 5.5, y = 2.0;
        boolean bool1 = true, bool2 = false;
        String str1 = "Hello", str2 = "World";

        // Арифметические операторы
        System.out.println("Арифметические операторы:");
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));
        System.out.println(a + " / " + b + " = " + (a / b));
        System.out.println(a + " % " + b + " = " + (a % b));

        // Операторы с плавающей точкой
        System.out.println("\nОператоры с плавающей точкой:");
        System.out.println(x + " + " + y + " = " + (x + y));
        System.out.println(x + " - " + y + " = " + (x - y));
        System.out.println(x + " * " + y + " = " + (x * y));
        System.out.println(x + " / " + y + " = " + (x / y));

        // Инкремент и декремент
        System.out.println("\nИнкремент и декремент:");
        int preInc = 5, postInc = 5;
        int preDec = 5, postDec = 5;

        System.out.println("Префиксный инкремент: ++preInc = " + (++preInc) + ", результат: " + preInc);
        System.out.println("Постфиксный инкремент: postInc++ = " + (postInc++) + ", результат: " + postInc);
        System.out.println("Префиксный декремент: --preDec = " + (--preDec) + ", результат: " + preDec);
        System.out.println("Постфиксный декремент: postDec-- = " + (postDec--) + ", результат: " + postDec);

        // Операторы сравнения
        System.out.println("\nОператоры сравнения:");
        System.out.println(a + " == " + b + " : " + (a == b));
        System.out.println(a + " != " + b + " : " + (a != b));
        System.out.println(a + " > " + b + " : " + (a > b));
        System.out.println(a + " < " + b + " : " + (a < b));
        System.out.println(a + " >= " + b + " : " + (a >= b));
        System.out.println(a + " <= " + b + " : " + (a <= b));

        // Логические операторы
        System.out.println("\nЛогические операторы:");
        System.out.println(bool1 + " && " + bool2 + " : " + (bool1 && bool2));
        System.out.println(bool1 + " || " + bool2 + " : " + (bool1 || bool2));
        System.out.println("!" + bool1 + " : " + (!bool1));
        System.out.println(bool1 + " ^ " + bool2 + " : " + (bool1 ^ bool2));

        // Побитовые операторы
        System.out.println("\nПобитовые операторы:");
        int num1 = 5, num2 = 3; // 5 = 101, 3 = 011
        System.out.println(num1 + " & " + num2 + " = " + (num1 & num2)); // 101 & 011 = 001 (1)
        System.out.println(num1 + " | " + num2 + " = " + (num1 | num2)); // 101 | 011 = 111 (7)
        System.out.println(num1 + " ^ " + num2 + " = " + (num1 ^ num2)); // 101 ^ 011 = 110 (6)
        System.out.println("~" + num1 + " = " + (~num1));
        System.out.println(num1 + " << 1 = " + (num1 << 1)); // 101 << 1 = 1010 (10)
        System.out.println(num1 + " >> 1 = " + (num1 >> 1)); // 101 >> 1 = 10 (2)
        System.out.println(num1 + " >>> 1 = " + (num1 >>> 1));

        // Строковые операторы
        System.out.println("\nСтроковые операторы:");
        System.out.println(str1 + " + " + str2 + " = " + (str1 + str2));
        System.out.println(str1 + " + " + a + " = " + (str1 + a));
        System.out.println(a + " + " + b + " + " + str1 + " = " + (a + b + str1));

        // Операторы присваивания
        System.out.println("\nОператоры присваивания:");
        int temp = a;
        temp += b; System.out.println("a += b : " + temp);
        temp = a; temp -= b; System.out.println("a -= b : " + temp);
        temp = a; temp *= b; System.out.println("a *= b : " + temp);
        temp = a; temp /= b; System.out.println("a /= b : " + temp);
        temp = a; temp %= b; System.out.println("a %= b : " + temp);

        // Тернарный оператор
        System.out.println("\nТернарный оператор:");
        String result = (a > b) ? a + " больше " + b : a + " меньше или равно " + b;
        System.out.println(result);
    }

    /**
     * Практика #2 - Демонстрация оператора instanceof
     */
    private static void practice2() {
        System.out.println("\n=== Практика #2 - instanceof ===");

        // Создаем объекты разных типов
        String text = "Hello";
        Integer number = 42;
        Object obj = new Object();
        String nullString = null;

        // Демонстрация instanceof с разными типами
        System.out.println("text instanceof String: " + (text instanceof String));
        System.out.println("number instanceof Integer: " + (number instanceof Integer));
        System.out.println("number instanceof Number: " + (number instanceof Number));
        System.out.println("obj instanceof Object: " + (obj instanceof Object));
        System.out.println("obj instanceof String: " + (obj instanceof String));

        // Демонстрация instanceof с null
        System.out.println("\nРабота с null:");
        System.out.println("nullString instanceof String: " + (nullString instanceof String));

        // Демонстрация с наследованием
        System.out.println("\nНаследование:");
        Animal animal = new Animal();
        Dog dog = new Dog();
        Animal animalDog = new Dog();

        System.out.println("animal instanceof Animal: " + (animal instanceof Animal));
        System.out.println("dog instanceof Dog: " + (dog instanceof Dog));
        System.out.println("dog instanceof Animal: " + (dog instanceof Animal));
        System.out.println("animalDog instanceof Animal: " + (animalDog instanceof Animal));
        System.out.println("animalDog instanceof Dog: " + (animalDog instanceof Dog));
        System.out.println("animal instanceof Dog: " + (animal instanceof Dog));
    }

    /**
     * Вложенный класс для демонстрации наследования
     */
    static class Animal {
        // Базовый класс
    }

    /**
     * Вложенный класс-наследник
     */
    static class Dog extends Animal {
        // Производный класс
    }

    /**
     * Главный метод программы
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        practice1(); // Демонстрация операторов
        practice2(); // Демонстрация instanceof
    }
}