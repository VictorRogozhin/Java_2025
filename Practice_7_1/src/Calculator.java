public interface Calculator {
    // Дефолтный метод (неабстрактный)
    default double add(double a, double b) {
        System.out.println("Выполняется сложение через дефолтный метод");
        return a + b;
    }

    // Статический метод
    static double multiply(double a, double b) {
        System.out.println("Выполняется умножение через статический метод");
        return a * b;
    }

    // Абстрактный метод
    double subtract(double a, double b);
}