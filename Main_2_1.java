 class DataTypesPractice {
    // Практика #1 - Примеры всех типов данных
    private static void practice1() {
        System.out.println("=== Практика #1 ===");

        // Базовые типы с нулевыми значениями
        byte byteValue = 0;
        short shortValue = 0;
        int intValue = 0;
        long longValue = 0L;
        float floatValue = 0.0f;
        double doubleValue = 0.0;
        char charValue = '\u0000';
        boolean boolValue = false;

        // Классы-оболочки с null значениями
        Byte byteObj = null;
        Short shortObj = null;
        Integer intObj = null;
        Long longObj = null;
        Float floatObj = null;
        Double doubleObj = null;
        Character charObj = null;
        Boolean boolObj = null;

        System.out.println("Базовые типы:");
        System.out.println("byte: " + byteValue);
        System.out.println("short: " + shortValue);
        System.out.println("int: " + intValue);
        System.out.println("long: " + longValue);
        System.out.println("float: " + floatValue);
        System.out.println("double: " + doubleValue);
        System.out.println("char: " + (int)charValue);
        System.out.println("boolean: " + boolValue);
    }

    // Практика #2 - Имя в Unicode
    private static void practice2() {
        System.out.println("\n=== Практика #2 ===");
        // Unicode для "Иван"
        char i = '\u0418';
        char v = '\u0432';
        char a = '\u0430';
        char n = '\u043d';

        System.out.println("Имя в Unicode: " + i + v + a + n);
    }

    // Практика #3 - Область видимости
    private static void practice3() {
        System.out.println("\n=== Практика #3 ===");
        int a = 1;
        {
            int b = 2;
            System.out.println("a внутри блока: " + a);
            System.out.println("b внутри блока: " + b);
        }
        // int c = a + b; // Ошибка компиляции - b не видна вне блока
        System.out.println("Переменная b не видна вне блока, поэтому код не скомпилируется");
    }

    // Практика #4 - Перегрузка оператора +
    private static void practice4() {
        System.out.println("\n=== Практика #4 ===");
        String str = "Hello";
        int number = 42;
        double decimal = 3.14;
        boolean flag = true;
        char symbol = 'A';

        String result1 = str + number;
        String result2 = str + decimal;
        String result3 = str + flag;
        String result4 = str + symbol;
        String result5 = number + decimal + str;

        System.out.println("String + int: " + result1);
        System.out.println("String + double: " + result2);
        System.out.println("String + boolean: " + result3);
        System.out.println("String + char: " + result4);
        System.out.println("int + double + String: " + result5);
    }

    // Практика #5 - Арифметика с разными типами
    private static void practice5() {
        System.out.println("\n=== Практика #5 ===");
        byte b = 10;
        short s = 20;
        int i = 30;
        long l = 40L;
        float f = 50.5f;
        double d = 60.6;

        System.out.println("byte + short = int: " + (b + s));
        System.out.println("int + long = long: " + (i + l));
        System.out.println("long + float = float: " + (l + f));
        System.out.println("float + double = double: " + (f + d));
        System.out.println("int / double = double: " + (i / d));
    }

    // Практика #6 - Сужающее преобразование
    private static void practice6() {
        System.out.println("\n=== Практика #6 ===");
        int intValue = 1000;
        double doubleValue = 123.456;

        byte byteFromInt = (byte) intValue;
        short shortFromInt = (short) intValue;
        int intFromDouble = (int) doubleValue;
        byte byteFromDouble = (byte) doubleValue;

        System.out.println("int 1000 -> byte: " + byteFromInt);
        System.out.println("int 1000 -> short: " + shortFromInt);
        System.out.println("double 123.456 -> int: " + intFromDouble);
        System.out.println("double 123.456 -> byte: " + byteFromDouble);
    }

    // Практика #8 - Type inference с var
    private static void practice8() {
        System.out.println("\n=== Практика #8 ===");

        var name = "Виктор";
        var age = 25;
        var height = 1.75;
        var isStudent = true;
        var initial = 'I';

        System.out.println("var name = " + name + " (тип: " + name.getClass().getSimpleName() + ")");
        System.out.println("var age = " + age + " (тип: int)");
        System.out.println("var height = " + height + " (тип: double)");
        System.out.println("var isStudent = " + isStudent + " (тип: boolean)");
        System.out.println("var initial = " + initial + " (тип: char)");

        var numbers = new int[]{1, 2, 3, 4, 5};
        System.out.print("var numbers = [");
        for (var num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println("] (тип: int[])");
    }

    public static void main(String[] args) {
        practice1();
        practice2();
        practice3();
        practice4();
        practice5();
        practice6();
        practice8();
    }
}