class Child extends Parent {
    int value = 20;

    Child() {
        super(); // 1. Обращение к конструктору суперкласса
    }

    Child(int value) {
        super(value); // 1. Обращение к конструктору суперкласса с параметром
    }

    void show() {
        System.out.println("Поле Child: " + this.value);
        System.out.println("Поле Parent: " + super.value); // 2. Доступ к полю суперкласса
        super.display(); // 3. Доступ к методу суперкласса
    }
}