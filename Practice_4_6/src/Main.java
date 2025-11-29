//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Person person1 = new Person("John", 25);
    Person person2 = new Person("John", 25);
    Person person3 = new Person("Jane", 30);
    Person person4 = new Person("John", 30);

    System.out.println("person1.equals(person2): " + person1.equals(person2));
    System.out.println("person1.equals(person3): " + person1.equals(person3));
    System.out.println("person1.equals(person4): " + person1.equals(person4));
    System.out.println("person1.equals(null): " + person1.equals(null));
    System.out.println("person1.equals(\"test\"): " + person1.equals("test"));

    System.out.println("\nHash codes:");
    System.out.println("person1: " + person1.hashCode());
    System.out.println("person2: " + person2.hashCode());
    System.out.println("person3: " + person3.hashCode());

    System.out.println("\nString representations:");
    System.out.println("person1: " + person1.toString());
    System.out.println("person2: " + person2.toString());
}
