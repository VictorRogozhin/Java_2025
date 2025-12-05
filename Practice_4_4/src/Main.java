//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Calculator calc = new Calculator();
    System.out.println("add(2, 3) = " + calc.add(2, 3));
    System.out.println("add(2.5, 3.7) = " + calc.add(2.5, 3.7));

    Animal animal = new Animal();
    Dog dog = new Dog();
    System.out.println("Animal: " + animal.makeSound());
    System.out.println("Dog: " + dog.makeSound());

    Base base = new Base();
    Derived derived = new Derived();
    base.display();
    derived.display();
}
