/**
 * Демонстрация статических методов и вариантов их вызова
 *
 * @author Viktor
 * @version 1.0
 * @since 2024
 */

class A {
    public static int a = 1;
    public static int b;

    // Статический блок инициализации
    static {
        b = 2;
        System.out.println("Статический блок инициализации выполнен");
    }

    public static void printVars() {
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }

    // Нестатический метод для демонстрации доступа к статическим полям
    public void instanceMethod() {
        System.out.println("Вызов из нестатического метода:");
        printVars(); // Можно вызвать статический метод из нестатического
    }
}

/**
 * Другой класс для демонстрации вызовов
 */
class B {
    public static void demonstrateCalls() {
        System.out.println("=== Вызовы из другого класса ===");

        // 1. Вызов через имя класса
        A.printVars();

        // 2. Вызов через объект класса
        A obj = new A();
        obj.printVars();


        System.out.println("Прямой доступ к статическим полям:");
        System.out.println("A.a = " + A.a);
        System.out.println("A.b = " + A.b);
    }
}

/**
 * Класс-наследник для демонстрации наследования
 */
class C extends A {
    public static void demonstrateInheritance() {
        System.out.println("=== Вызовы из класса-наследника ===");

        // 4. Вызов через наследование - прямое использование
        printVars();

        // 5. Вызов через имя класса-наследника
        C.printVars();

        // 6. Вызов через объект класса-наследника
        C obj = new C();
        obj.printVars();

        // Демонстрация, что статические методы не переопределяются
        System.out.println("=== Демонстрация статического метода в наследнике ===");
        staticMethodInC();
    }

    // Это не переопределение, а сокрытие (method hiding)
    public static void printVars() {
        System.out.println("Переопределенный статический метод в классе C:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("Дополнительная логика в классе C");
    }

    public static void staticMethodInC() {
        System.out.println("Статический метод в классе C");
    }
}

/**
 * Главный класс для демонстрации всех вариантов вызова
 */
class StaticMethodDemo {
    // Статический метод в главном классе
    public static void demonstrateAllCalls() {
        System.out.println("=== Вызовы из того же класса ===");

        // 7. Вызов из статического метода того же класса
        A.printVars();

        // 8. Создание объекта и вызов через него
        A obj = new A();
        obj.printVars();

        // 9. Вызов из нестатического метода через объект
        obj.instanceMethod();
    }

    public static void main(String[] args) {
        System.out.println("Все варианты вызова метода printVars():");
        System.out.println();

        // Демонстрация из того же класса (фактически из главного класса)
        demonstrateAllCalls();

        System.out.println();

        // Демонстрация из другого класса
        B.demonstrateCalls();

        System.out.println();

        // Демонстрация из класса-наследника
        C.demonstrateInheritance();

        System.out.println();
        System.out.println("=== Дополнительные варианты ===");

        // 10. Вызов через ссылку на объект (полиморфизм не работает для статических методов)
        A cAsA = new C();
        cAsA.printVars(); // Вызовется A.printVars(), а не C.printVars()
    }
}