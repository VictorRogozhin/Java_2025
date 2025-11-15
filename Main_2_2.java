
class JavadocDemo {

    /**
     * Константа класса - значение числа Пи
     */
    public static final double PI = 3.14159;

    private String name;
    private int age;

    /**
     * Конструктор по умолчанию
     */
    public JavadocDemo() {
        this.name = "Unknown";
        this.age = 0;
    }

    /**
     * Конструктор с параметрами
     *
     * @param name имя пользователя
     * @param age возраст пользователя
     */
    public JavadocDemo(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Вычисляет площадь круга по заданному радиусу
     *
     * @param radius радиус круга
     * @return площадь круга
     * @throws IllegalArgumentException если радиус отрицательный
     */
    public double calculateCircleArea(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Радиус не может быть отрицательным");
        }
        return PI * radius * radius;
    }

    /**
     * Проверяет, является ли пользователь совершеннолетним
     *
     * @return true если возраст >= 18, иначе false
     * @see #setAge(int)
     * @see #getAge()
     */
    public boolean isAdult() {
        return age >= 18;
    }

    /**
     * Устанавливает имя пользователя
     *
     * @param name новое имя пользователя
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Возвращает имя пользователя
     *
     * @return текущее имя пользователя
     */
    public String getName() {
        return name;
    }

    /**
     * Устанавливает возраст пользователя
     *
     * @param age новый возраст пользователя
     * @throws IllegalArgumentException если возраст отрицательный
     */
    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        this.age = age;
    }

    /**
     * Возвращает возраст пользователя
     *
     * @return текущий возраст пользователя
     */
    public int getAge() {
        return age;
    }

    /**
     * Выводит информацию о пользователе в консоль
     *
     * @deprecated Используйте вместо этого метод {@link #getUserInfo()}
     */
    @Deprecated
    public void printUserInfo() {
        System.out.println("Имя: " + name + ", Возраст: " + age);
    }

    /**
     * Формирует строку с информацией о пользователе
     *
     * @return строка с информацией о пользователе
     */
    public String getUserInfo() {
        return "Имя: " + name + ", Возраст: " + age + ", Совершеннолетний: " + isAdult();
    }

    /**
     * Основной метод программы
     *
     * @param args аргументы командной строки
     */
    public static void main(String[] args) {
        // Создаем объект класса
        JavadocDemo demo = new JavadocDemo("Виктор", 20);

        // Демонстрация работы методов
        System.out.println("=== Демонстрация Javadoc класса ===");
        System.out.println(demo.getUserInfo());

        // Вычисление площади круга
        double area = demo.calculateCircleArea(5.0);
        System.out.println("Площадь круга с радиусом 5: " + area);

        // Проверка совершеннолетия
        System.out.println("Совершеннолетний: " + demo.isAdult());

        // Использование устаревшего метода
        demo.printUserInfo();
    }
}