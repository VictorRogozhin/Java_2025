class Parent {
    int value = 10;

    Parent() {
        System.out.println("Конструктор Parent");
    }

    Parent(int value) {
        this.value = value;
    }

    void display() {
        System.out.println("Метод Parent: " + value);
    }
}