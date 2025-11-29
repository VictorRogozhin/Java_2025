class Parent {
    public final void finalMethod() {
        System.out.println("Final метод родителя");
    }
}

class Child extends Parent {
    // Ошибка компиляции: нельзя переопределить final метод
    // @Override
    // public void finalMethod() { }
}