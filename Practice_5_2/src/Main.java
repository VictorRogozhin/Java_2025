//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
// Способы вызова методов вложенного класса из интерфейса

    // 1. Создание экземпляра вложенного класса
    MyInterface.NestedClass nestedObj = new MyInterface.NestedClass("Hello World");
    nestedObj.display();

    // 2. Вызов статического метода вложенного класса
    MyInterface.NestedClass.staticMethod();

    // 3. Использование вложенного класса в реализации
    MyImplementation impl = new MyImplementation();
    impl.interfaceMethod();

    // Дополнительный пример с разными способами создания
    System.out.println("\nДополнительные примеры:");

    // Импорт можно использовать для удобства
    // import package.MyInterface.NestedClass;
    // Тогда можно создавать просто: NestedClass obj = new NestedClass();

    MyInterface.NestedClass anotherObj = new MyInterface.NestedClass("Тестовые данные");
    anotherObj.display();
}
