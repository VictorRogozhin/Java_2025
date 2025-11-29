//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Демонстрация final метода
    Parent parent = new Parent();
    parent.finalMethod();

    Child child = new Child();
    child.finalMethod(); // Наследует final метод

    // Демонстрация final класса
    FinalClass finalObj = new FinalClass();
    finalObj.method();
}
