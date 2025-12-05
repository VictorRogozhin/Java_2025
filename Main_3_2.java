
/**
 * Класс для демонстрации спецификаторов доступа
 */
class AccessDemo {
    // Поля с разными спецификаторами доступа
    public String publicField = "Public поле";
    protected String protectedField = "Protected поле";
    String defaultField = "Default поле (package-private)";
    private String privateField = "Private поле";

    // Методы для доступа к private полю (инкапсуляция)
    public String getPrivateField() {
        return privateField;
    }

    public void setPrivateField(String value) {
        this.privateField = value;
    }

    // Методы с разными спецификаторами доступа
    public void publicMethod() {
        System.out.println("Public метод");
    }

    protected void protectedMethod() {
        System.out.println("Protected метод");
    }

    void defaultMethod() {
        System.out.println("Default метод (package-private)");
    }

    private void privateMethod() {
        System.out.println("Private метод");
    }

    // Метод для демонстрации доступа внутри класса
    public void demonstrateInternalAccess() {
        System.out.println("\n=== Доступ внутри класса ===");
        System.out.println(publicField);
        System.out.println(protectedField);
        System.out.println(defaultField);
        System.out.println(privateField);

        publicMethod();
        protectedMethod();
        defaultMethod();
        privateMethod();
    }
}

/**
 * Класс в том же пакете (package-private)
 */
class SamePackageClass {
    public void testAccess() {
        AccessDemo demo = new AccessDemo();

        System.out.println("\n=== Доступ из того же пакета ===");

        // Доступ к полям
        System.out.println(demo.publicField);
        System.out.println(demo.protectedField);
        System.out.println(demo.defaultField);
        // System.out.println(demo.privateField);

        // Доступ к методам
        demo.publicMethod();
        demo.protectedMethod();
        demo.defaultMethod();

        // Доступ к private полю через public методы
        System.out.println("Через геттер: " + demo.getPrivateField());
    }
}

/**
 * Класс-наследник в том же пакете
 */
class SubClassSamePackage extends AccessDemo {
    public void testAccess() {
        System.out.println("\n=== Доступ из подкласса в том же пакете ===");

        // Доступ к полям
        System.out.println(publicField);
        System.out.println(protectedField);
        System.out.println(defaultField);

        // Доступ к методам
        publicMethod();
        protectedMethod();
        defaultMethod();
    }
}

/**
 * Главный класс для демонстрации
 */
class AccessModifiersDemo {
    public static void main(String[] args) {
        AccessDemo demo = new AccessDemo();

        // 1. Демонстрация доступа внутри класса
        demo.demonstrateInternalAccess();

        // 2. Демонстрация доступа из того же пакета
        SamePackageClass samePackage = new SamePackageClass();
        samePackage.testAccess();

        // 3. Демонстрация доступа из подкласса в том же пакете
        SubClassSamePackage subClass = new SubClassSamePackage();
        subClass.testAccess();

        // 4. Демонстрация инкапсуляции
        System.out.println("\n=== Демонстрация инкапсуляции ===");
        System.out.println("Private поле до изменения: " + demo.getPrivateField());
        demo.setPrivateField("Новое значение");
        System.out.println("Private поле после изменения: " + demo.getPrivateField());
    }
}