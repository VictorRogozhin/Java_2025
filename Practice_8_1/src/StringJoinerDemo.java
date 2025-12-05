import java.util.StringJoiner;

public class StringJoinerDemo {

    public void demonstrateStringJoiner() {
        // Пример 1: Простое соединение с разделителем
        StringJoiner sj1 = new StringJoiner(", ");
        sj1.add("Яблоко");
        sj1.add("Банан");
        sj1.add("Апельсин");
        System.out.println("Фрукты: " + sj1.toString());

        // Пример 2: С префиксом и суффиксом
        StringJoiner sj2 = new StringJoiner(" | ", "[ ", " ]");
        sj2.add("Java");
        sj2.add("Python");
        sj2.add("C++");
        System.out.println("Языки: " + sj2.toString());

        // Пример 3: Объединение StringJoiner
        StringJoiner sj3 = new StringJoiner(", ", "Предметы: {", "}");
        sj3.add("Математика");
        sj3.add("Физика");

        StringJoiner sj4 = new StringJoiner("; ", "Студенты: [", "]");
        sj4.add("Иван");
        sj4.add("Мария");

        sj3.merge(sj4);
        System.out.println("Объединенный: " + sj3.toString());
    }
}