public class SimpleCalculator implements Calculator {
    // Реализация абстрактного метода
    @Override
    public double subtract(double a, double b) {
        return a - b;
    }

    // Переопределение дефолтного метода
    @Override
    public double add(double a, double b) {
        System.out.println("Переопределенный метод сложения");
        return a + b;
    }
}