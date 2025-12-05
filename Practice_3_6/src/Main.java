
void main() {
    System.out.println("=== Демонстрация инициализации final полей ===");

    // Создаем объекты с разными способами инициализации
    A obj1 = new A();
    System.out.println("obj1.a (при объявлении): " + obj1.a);
    System.out.println("obj1.b (в конструкторе): " + obj1.b);
    System.out.println("obj1.d (в блоке инициализации): " + obj1.d);

    A obj2 = new A(30);
    System.out.println("obj2.c (в параметризованном конструкторе): " + obj2.c);

    B obj3 = new B();
    System.out.println("obj3.e (через метод): " + obj3.e);
    System.out.println("obj3.f (через вычисление): " + obj3.f);
    System.out.println("obj3.h (через другой final): " + obj3.h);

    C obj4 = new C();
    System.out.println("obj4.i,j,k (в конструкторе): " + obj4.i + ", " + obj4.j + ", " + obj4.k);

    C obj5 = new C(111, 222, 333);
    System.out.println("obj5.i,j,k (в параметризованном конструкторе): " + obj5.i + ", " + obj5.j + ", " + obj5.k);

    System.out.println("\n=== Демонстрация final параметров и локальных переменных ===");
    FinalExamples examples = new FinalExamples();
    examples.processFinalParam(500);

    FinalClass finalObj = new FinalClass();
    System.out.println("FinalClass.value: " + finalObj.value);
}
