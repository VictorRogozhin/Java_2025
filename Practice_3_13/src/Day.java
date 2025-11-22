/**
 * Простое перечисление дней недели
 */
public enum Day {
    MONDAY("Понедельник", true),
    TUESDAY("Вторник", true),
    WEDNESDAY("Среда", true),
    THURSDAY("Четверг", true),
    FRIDAY("Пятница", true),
    SATURDAY("Суббота", false),
    SUNDAY("Воскресенье", false);

    private final String russianName;
    private final boolean isWeekday;

    Day(String russianName, boolean isWeekday) {
        this.russianName = russianName;
        this.isWeekday = isWeekday;
    }

    public String getRussianName() {
        return russianName;
    }

    public boolean isWeekday() {
        return isWeekday;
    }

    public boolean isWeekend() {
        return !isWeekday;
    }

    // Метод для получения следующего дня
    public Day nextDay() {
        Day[] days = values();
        return days[(this.ordinal() + 1) % days.length];
    }

    // Метод для получения предыдущего дня
    public Day previousDay() {
        Day[] days = values();
        int prevIndex = (this.ordinal() - 1 + days.length) % days.length;
        return days[prevIndex];
    }
}