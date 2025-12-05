public class ExceptionExample {

    // Метод, который генерирует исключение, но не обрабатывает его
    public void generateUnhandledException() {
        System.out.println("Генерация неперехваченного исключения...");
        // Это приведет к NullPointerException
        String text = null;
        int length = text.length(); // Здесь возникнет исключение
        System.out.println("Этот текст не будет выведен");
    }

    // Метод, который генерирует и перехватывает исключение
    public void generateHandledException() {
        System.out.println("\nГенерация перехваченного исключения...");
        try {
            // Это приведет к ArithmeticException (деление на ноль)
            int result = 10 / 0;
            System.out.println("Результат: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Исключение перехвачено: " + e.getMessage());
            System.out.println("Программа продолжает работу...");
        }
    }

    // Метод, который показывает стек вызовов
    public void methodA() {
        System.out.println("Метод A вызывается");
        methodB();
    }

    public void methodB() {
        System.out.println("Метод B вызывается");
        methodC();
    }

    public void methodC() {
        System.out.println("Метод C вызывается");
        // Генерируем исключение, которое будет передано вверх по стеку
        throw new RuntimeException("Исключение из метода C");
    }
}