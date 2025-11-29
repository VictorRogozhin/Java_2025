public class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object obj) {
        // 1. Проверка на ссылку на себя
        if (this == obj) return true;

        // 2. Проверка на null
        if (obj == null) return false;

        // 3. Проверка на тот же класс (учитывая наследование)
        if (getClass() != obj.getClass()) return false;

        // 4. Приведение типа
        Person other = (Person) obj;

        // 5. Сравнение полей
        if (age != other.age) return false;

        // 6. Безопасное сравнение строк (учет null)
        if (name == null) {
            return other.name == null;
        } else {
            return name.equals(other.name);
        }
    }

    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + (name != null ? name.hashCode() : 0);
        result = 31 * result + age;
        return result;
    }

    @Override
    public String toString() {
        return "Person{name='" + name + "', age=" + age + "}";
    }
}