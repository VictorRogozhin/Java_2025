final class FinalClass {
    public void method() {
        System.out.println("Метод final класса");
    }
}

// Ошибка компиляции: нельзя наследовать final класс
// class ExtendedClass extends FinalClass { }