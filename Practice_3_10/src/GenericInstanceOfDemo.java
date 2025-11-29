import java.util.ArrayList;
import java.util.List;

public class GenericInstanceOfDemo {

    // Практика #1: Использование instanceof с параметризованными классами
    public static void practice1() {
        System.out.println("=== Практика #1: instanceof с параметризованными классами ===");

        // Создаем объекты разных параметризованных типов
        Box<String> stringBox = new Box<>();
        stringBox.setItem("Hello");

        Box<Integer> integerBox = new Box<>();
        integerBox.setItem(42);

        Box<Animal> animalBox = new Box<>();
        animalBox.setItem(new Cat("Whiskers"));

        List<Box<?>> boxes = new ArrayList<>();
        boxes.add(stringBox);
        boxes.add(integerBox);
        boxes.add(animalBox);

        // Использование instanceof с параметризованными классами
        for (Box<?> box : boxes) {
            Object item = box.getItem();

            // Проверка типа содержимого Box
            if (item instanceof String) {
                System.out.println("Box содержит String: " + item);
            } else if (item instanceof Integer) {
                System.out.println("Box содержит Integer: " + item);
            } else if (item instanceof Animal) {
                System.out.println("Box содержит Animal: " + ((Animal) item).getName());

                // Дополнительная проверка для конкретного типа Animal
                if (item instanceof Cat) {
                    ((Cat) item).meow();
                } else if (item instanceof Dog) {
                    ((Dog) item).bark();
                }
            }
        }

        // Проверка самого Box с учетом generic типа (ограниченно из-за стирания типов)
        System.out.println("\nПроверка типов Box:");
        if (stringBox instanceof Box) {
            System.out.println("stringBox является экземпляром Box");
        }
    }
}