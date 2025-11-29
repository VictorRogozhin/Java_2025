public interface MyInterface {
    // Статический вложенный класс внутри интерфейса
    public static class NestedClass {
        private String data;

        public NestedClass(String data) {
            this.data = data;
        }

        public void display() {
            System.out.println("Данные из вложенного класса: " + data);
        }

        public static void staticMethod() {
            System.out.println("Статический метод вложенного класса");
        }
    }

    // Метод интерфейса (необязательный для демонстрации)
    void interfaceMethod();
}