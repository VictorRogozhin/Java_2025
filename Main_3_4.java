/**
 * Демонстрация перегрузки и переопределения методов в Java
 *
 * @author Viktor
 * @version 1.0
 * @since 2024
 */

// Базовый класс для демонстрации переопределения
class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    // Метод, который будет переопределен в подклассах
    public void makeSound() {
        System.out.println(name + " издает какой-то звук");
    }

    // Перегруженные методы - пример перегрузки (overloading)
    public void eat() {
        System.out.println(name + " ест");
    }

    public void eat(String food) {
        System.out.println(name + " ест " + food);
    }

    public void eat(String food, int amount) {
        System.out.println(name + " ест " + amount + " порций " + food);
    }

    // Перегрузка с разными типами параметров
    public void move() {
        System.out.println(name + " двигается");
    }

    public void move(int distance) {
        System.out.println(name + " проходит " + distance + " метров");
    }

    public void move(String direction) {
        System.out.println(name + " двигается в направлении " + direction);
    }

    // Метод, который НЕ будет переопределен
    public final void breathe() {
        System.out.println(name + " дышит");
    }
}

// Подкласс для демонстрации переопределения
class Dog extends Animal {
    public Dog(String name) {
        super(name);
    }

    // Переопределение метода (override)
    @Override
    public void makeSound() {
        System.out.println(name + " гавкает: Гав-гав!");
    }

    // Дополнительная перегрузка в подклассе
    public void eat(String food, boolean isHungry) {
        if (isHungry) {
            System.out.println(name + " жадно ест " + food);
        } else {
            System.out.println(name + " не хочет есть " + food);
        }
    }
}

// Еще один подкласс для демонстрации переопределения
class Cat extends Animal {
    public Cat(String name) {
        super(name);
    }

    // Переопределение метода (override)
    @Override
    public void makeSound() {
        System.out.println(name + " мяукает: Мяу-мяу!");
    }

    // Переопределение с вызовом родительского метода
    @Override
    public void move() {
        super.move(); // Вызов родительской реализации
        System.out.println(name + " грациозно крадется");
    }
}

// Класс для демонстрации перегрузки без наследования
class Calculator {

    // Перегрузка методов сложения
    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public String add(String a, String b) {
        return a + b; // Конкатенация для строк
    }

    // Перегрузка с varargs
    public int add(int... numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }
}

/**
 * Главный класс для демонстрации
 */
class MethodOverloadingOverridingDemo {

    public static void main(String[] args) {
        System.out.println("=== Демонстрация перегрузки методов ===");

        Calculator calc = new Calculator();

        // Вызов перегруженных методов
        System.out.println("calc.add(5, 3) = " + calc.add(5, 3));
        System.out.println("calc.add(5.5, 3.2) = " + calc.add(5.5, 3.2));
        System.out.println("calc.add(1, 2, 3) = " + calc.add(1, 2, 3));
        System.out.println("calc.add(\"Hello\", \" World\") = " + calc.add("Hello", " World"));
        System.out.println("calc.add(1, 2, 3, 4, 5) = " + calc.add(1, 2, 3, 4, 5));

        System.out.println("\n=== Демонстрация переопределения методов ===");

        // Создаем объекты разных классов
        Animal genericAnimal = new Animal("Неизвестное животное");
        Animal dog = new Dog("Бобик");
        Animal cat = new Cat("Мурзик");

        // Демонстрация полиморфизма
        Animal[] animals = {genericAnimal, dog, cat};

        for (Animal animal : animals) {
            animal.makeSound(); // Вызовется переопределенный метод для каждого объекта
        }

        System.out.println("\n=== Демонстрация перегрузки в иерархии наследования ===");

        Dog myDog = new Dog("Шарик");

        // Перегруженные методы из родительского класса
        myDog.eat();
        myDog.eat("кость");
        myDog.eat("мясо", 3);

        // Перегруженный метод из класса Dog
        myDog.eat("корм", true);
        myDog.eat("овощи", false);

        // Демонстрация переопределения move() у Cat
        Cat myCat = new Cat("Барсик");
        myCat.move();

        System.out.println("\n=== Демонстрация вызова родительского метода ===");

        // final метод - нельзя переопределить
        myDog.breathe();
        myCat.breathe();
    }

    // Дополнительные примеры перегрузки в том же классе
    public static void exampleMethod() {
        System.out.println("Метод без параметров");
    }

    public static void exampleMethod(String text) {
        System.out.println("Метод с текстом: " + text);
    }

    public static void exampleMethod(int number) {
        System.out.println("Метод с числом: " + number);
    }

    public static void exampleMethod(String text, int number) {
        System.out.println("Метод с текстом и числом: " + text + ", " + number);
    }
}