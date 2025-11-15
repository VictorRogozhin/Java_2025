public class A {
    // Вариант 1: Инициализация при объявлении
    public final int a = 10;

    // Вариант 2: Инициализация в конструкторе
    public int b;
    public A() {
        this.b = 20;
    }

    // Вариант 3: Инициализация в параметризованном конструкторе
    public int c;
    public A(int value) {
        this.c = value;
    }

    // Вариант 4: Инициализация в блоке инициализации
    public final int d;
    {
        d = 40;
    }
}