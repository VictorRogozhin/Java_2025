// Класс для валидации возраста с использованием собственного исключения
public class AgeValidator {

    // Метод, который может выбросить наше собственное исключение
    public void validateAge(int age) throws NegativeAgeException {
        if (age < 0) {
            throw new NegativeAgeException("Недопустимый возраст: " + age +
                    ". Возраст не может быть отрицательным.");
        } else if (age > 150) {
            throw new NegativeAgeException("Недопустимый возраст: " + age +
                    ". Возраст не может превышать 150 лет.");
        }
        System.out.println("Возраст " + age + " лет корректен.");
    }

    // Метод с обработкой разных конструкторов
    public void demonstrateConstructors() {
        System.out.println("=== ДЕМОНСТРАЦИЯ РАЗНЫХ КОНСТРУКТОРОВ ===");

        try {
            // Используем конструктор с сообщением
            throw new NegativeAgeException("Ошибка валидации возраста");
        } catch (NegativeAgeException e) {
            System.out.println("1. Конструктор с сообщением: " + e.getMessage());
        }

        try {
            // Используем конструктор без параметров
            throw new NegativeAgeException();
        } catch (NegativeAgeException e) {
            System.out.println("2. Конструктор без параметров: " + e.getMessage());
        }

        try {
            // Используем конструктор с сообщением и причиной
            Exception cause = new IllegalArgumentException("Некорректный ввод");
            throw new NegativeAgeException("Внутренняя ошибка", cause);
        } catch (NegativeAgeException e) {
            System.out.println("3. Конструктор с сообщением и причиной: " + e.getMessage());
            System.out.println("   Причина: " + e.getCause().getMessage());
        }
    }
}