public class B {
    // Вариант 5: Инициализация через вызов метода
    public final int e = initializeE();

    private int initializeE() {
        return 50;
    }

    // Вариант 6: Инициализация через вычисление
    public final int f = calculateF();

    private int calculateF() {
        return 2 * 3 * 10;
    }

    // Вариант 7: Инициализация через другой final
    public final int g = 70;
    public final int h = g + 10;
}