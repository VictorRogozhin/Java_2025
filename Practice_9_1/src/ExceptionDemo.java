public class ExceptionDemo {

    // 1. ArithmeticException - деление на ноль
    public void demonstrateArithmeticException() {
        System.out.println("1. ArithmeticException (деление на ноль):");
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("   Поймано исключение: " + e.getMessage());
            System.out.println("   Рекомендация: Проверьте делитель перед делением");
        }
    }

    // 2. ArrayIndexOutOfBoundsException - выход за границы массива
    public void demonstrateArrayIndexException() {
        System.out.println("\n2. ArrayIndexOutOfBoundsException (выход за границы массива):");
        int[] numbers = {1, 2, 3};
        try {
            int value = numbers[5]; // Неверный индекс
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("   Поймано исключение: " + e.getMessage());
            System.out.println("   Рекомендация: Проверяйте индекс перед доступом к элементу");
        }
    }

    // 3. IllegalArgumentException - недопустимый аргумент
    public void demonstrateIllegalArgumentException(int age) {
        System.out.println("\n3. IllegalArgumentException (недопустимый аргумент):");
        try {
            if (age < 0 || age > 150) {
                throw new IllegalArgumentException("Возраст должен быть от 0 до 150");
            }
            System.out.println("   Возраст корректен: " + age);
        } catch (IllegalArgumentException e) {
            System.out.println("   Поймано исключение: " + e.getMessage());
            System.out.println("   Рекомендация: Валидируйте входные параметры");
        }
    }

    // 4. ClassCastException - неверное приведение типов
    public void demonstrateClassCastException() {
        System.out.println("\n4. ClassCastException (неверное приведение типов):");
        try {
            Object obj = "Это строка";
            Integer number = (Integer) obj; // Неверное приведение
        } catch (ClassCastException e) {
            System.out.println("   Поймано исключение: " + e.getMessage());
            System.out.println("   Рекомендация: Используйте instanceof перед приведением");
        }
    }

    // 5. NullPointerException - обращение к null
    public void demonstrateNullPointerException() {
        System.out.println("\n5. NullPointerException (обращение к null):");
        try {
            String text = null;
            int length = text.length(); // Обращение к методу null объекта
        } catch (NullPointerException e) {
            System.out.println("   Поймано исключение: " + e.getMessage());
            System.out.println("   Рекомендация: Проверяйте объекты на null перед использованием");
        }
    }

    // Дополнительный метод: создание собственного исключения
    public void demonstrateCustomException() {
        System.out.println("\n6. Пользовательское исключение:");
        try {
            throw new MyCustomException("Это наше собственное исключение");
        } catch (MyCustomException e) {
            System.out.println("   Поймано пользовательское исключение: " + e.getMessage());
        }
    }
}

// Пользовательский класс исключения
class MyCustomException extends Exception {
    public MyCustomException(String message) {
        super(message);
    }
}