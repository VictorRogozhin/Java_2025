//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Демонстрация @Override
    Dog dog = new Dog();
    dog.makeSound();

    // Демонстрация @Deprecated
    OldClass oldObj = new OldClass();
    oldObj.oldMethod();

    // Демонстрация @SuppressWarnings
    WarningDemo demo = new WarningDemo();
    demo.processData();

    // Демонстрация пользовательской аннотации
    MyService service = new MyService();
    service.execute();
}
