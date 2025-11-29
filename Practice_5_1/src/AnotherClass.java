public class AnotherClass {
    public void testAccess() {
        OuterClass outer = new OuterClass();

        // Доступ к public внутреннему классу из другого класса
        OuterClass.PublicInner publicInner = outer.new PublicInner();
        publicInner.accessOuter();
    }
}