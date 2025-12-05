// Собственный класс исключения для отрицательного возраста
public class NegativeAgeException extends Exception {

    // Конструктор 1: без параметров (сообщение по умолчанию)
    public NegativeAgeException() {
        super("Возраст не может быть отрицательным");
    }

    // Конструктор 2: с сообщением об ошибке
    public NegativeAgeException(String message) {
        super(message);
    }

    // Конструктор 3: с сообщением и причиной (другой Exception)
    public NegativeAgeException(String message, Throwable cause) {
        super(message, cause);
    }

    // Дополнительный конструктор: только с причиной
    public NegativeAgeException(Throwable cause) {
        super(cause);
    }
}