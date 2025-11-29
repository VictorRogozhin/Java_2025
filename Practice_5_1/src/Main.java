//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    OuterClass outer = new OuterClass();

    System.out.println("=== Практика 1: Спецификаторы доступа внутренних классов ===");

    // Public внутренний класс - доступен везде
    OuterClass.PublicInner publicInner = outer.new PublicInner();
    publicInner.accessOuter();

    // Protected внутренний класс - доступен в том же пакете
    OuterClass.ProtectedInner protectedInner = outer.new ProtectedInner();
    protectedInner.accessOuter();

    // Package-private внутренний класс - доступен в том же пакете
    OuterClass.PackageInner packageInner = outer.new PackageInner();
    packageInner.accessOuter();

    System.out.println("\n=== Практика 2: Доступ внутреннего класса к внешнему ===");
    // Демонстрируется в методах accessOuter() выше

    System.out.println("\n=== Практика 3: Доступ внешнего класса к внутренним ===");
    outer.accessInnerClasses();

    System.out.println("\n=== Доступ из другого класса ===");
    AnotherClass another = new AnotherClass();
    another.testAccess();
}
