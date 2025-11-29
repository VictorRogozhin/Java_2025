import java.util.ArrayList;
import java.util.List;

public class GenericBoundsDemo {

    // Практика #2: <? extends T> - чтение из коллекции (producer)
    public static void printAnimals(List<? extends Animal> animals) {
        System.out.println("=== <? extends Animal> - чтение животных ===");
        for (Animal animal : animals) {
            System.out.println("Животное: " + animal.getName());

            // Можем вызывать методы Animal, но не можем добавлять новые элементы
            if (animal instanceof Cat) {
                ((Cat) animal).meow();
            } else if (animal instanceof Dog) {
                ((Dog) animal).bark();
            }
        }
    }

    // Практика #2: <? super T> - запись в коллекцию (consumer)
    public static void addCats(List<? super Cat> catList) {
        System.out.println("=== <? super Cat> - добавление котов ===");
        catList.add(new Cat("Мурзик"));
        catList.add(new Cat("Барсик"));
    }

    // Комбинированный пример с PECS (Producer Extends, Consumer Super)
    public static void copyAnimals(List<? extends Animal> source,
                                   List<? super Animal> destination) {
        System.out.println("=== Копирование животных (PECS) ===");
        for (Animal animal : source) {
            destination.add(animal);
        }
    }

    // Демонстрация bounded type parameters в классе
    public static class Cage<T extends Animal> {
        private T occupant;

        public void setOccupant(T occupant) {
            this.occupant = occupant;
        }

        public T getOccupant() {
            return occupant;
        }

        public void makeSound() {
            if (occupant != null) {
                System.out.print("В клетке: ");
                if (occupant instanceof Cat) {
                    ((Cat) occupant).meow();
                } else if (occupant instanceof Dog) {
                    ((Dog) occupant).bark();
                } else {
                    System.out.println(occupant.getName() + " издает звук");
                }
            }
        }
    }

    public static void demonstrateBounds() {
        // Создаем списки разных типов
        List<Cat> cats = new ArrayList<>();
        cats.add(new Cat("Васька"));
        cats.add(new Cat("Мурка"));

        List<Dog> dogs = new ArrayList<>();
        dogs.add(new Dog("Шарик"));
        dogs.add(new Dog("Бобик"));

        List<Animal> animals = new ArrayList<>();
        List<Object> objects = new ArrayList<>();

        // <? extends Animal> - можно передавать List<Cat>, List<Dog>, List<Animal>
        printAnimals(cats);
        printAnimals(dogs);
        printAnimals(animals);

        // <? super Cat> - можно передавать List<Cat>, List<Animal>, List<Object>
        addCats(cats);
        addCats(animals);
        addCats(objects);

        // Копирование с PECS
        copyAnimals(cats, animals);
        copyAnimals(dogs, animals);

        // Демонстрация bounded type parameters
        Cage<Cat> catCage = new Cage<>();
        catCage.setOccupant(new Cat("Персик"));
        catCage.makeSound();

        Cage<Dog> dogCage = new Cage<>();
        dogCage.setOccupant(new Dog("Рекс"));
        dogCage.makeSound();
    }
}