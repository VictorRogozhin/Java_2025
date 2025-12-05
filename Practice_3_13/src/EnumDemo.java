/**
 * Демонстрационный класс для работы с перечислениями
 */
public class EnumDemo {

    public static void practice1() {
        System.out.println("=== Практика #1: Инициализация элементов перечисления ===");

        // Демонстрация перечисления Planet
        double earthWeight = 75; // вес на Земле в кг

        System.out.println("Вес на разных планетах для объекта массой " + earthWeight + " кг:");
        for (Planet p : Planet.values()) {
            double weightOnPlanet = earthWeight * p.surfaceGravity() / Planet.EARTH.surfaceGravity();
            System.out.printf("На %s: %.2f кг%n", p, weightOnPlanet);
        }

        // Использование в switch
        Planet currentPlanet = Planet.MARS;
        switch (currentPlanet) {
            case EARTH:
                System.out.println("\nМы на Земле!");
                break;
            case MARS:
                System.out.println("\nМы на Марсе!");
                break;
            case JUPITER:
                System.out.println("\nМы на Юпитере!");
                break;
            default:
                System.out.println("\nМы на другой планете!");
        }
    }

    public static void practice2() {
        System.out.println("\n=== Практика #2: Перечисление с дополнительными методами ===");

        // Демонстрация математических операций
        double x = 10.0;
        double y = 3.0;

        System.out.println("Математические операции:");
        for (Operation op : Operation.values()) {
            double result = op.safeApply(x, y);
            System.out.printf("%.1f %s %.1f = %.2f%n", x, op.getSymbol(), y, result);
        }

        // Поиск операции по символу
        String symbol = "*";
        Operation foundOp = Operation.fromSymbol(symbol);
        System.out.printf("\nОперация для символа '%s': %s%n", symbol, foundOp);
        System.out.printf("Результат: %.1f %s %.1f = %.1f%n", x, symbol, y, foundOp.apply(x, y));

        // Обработка ошибок
        System.out.println("\nОбработка ошибок:");
        Operation.DIVIDE.safeApply(10, 0);
    }

    public static void demonstrateDayEnum() {
        System.out.println("\n=== Дополнительный пример: Дни недели ===");

        Day today = Day.MONDAY;
        System.out.println("Сегодня: " + today.getRussianName());
        System.out.println("Рабочий день: " + today.isWeekday());
        System.out.println("Выходной: " + today.isWeekend());

        System.out.println("\nНеделя по порядку:");
        Day day = Day.MONDAY;
        for (int i = 0; i < 7; i++) {
            System.out.println(day.getRussianName() +
                    " (рабочий: " + day.isWeekday() +
                    ", выходной: " + day.isWeekend() + ")");
            day = day.nextDay();
        }

        // Использование в switch
        System.out.println("\nИспользование в switch:");
        Day currentDay = Day.FRIDAY;
        switch (currentDay) {
            case MONDAY:
                System.out.println("Начало недели!");
                break;
            case FRIDAY:
                System.out.println("Пятница! Скоро выходные!");
                break;
            case SATURDAY: case SUNDAY:
                System.out.println("Выходные!");
                break;
            default:
                System.out.println("Обычный рабочий день");
        }
    }

    public static void demonstrateEnumFeatures() {
        System.out.println("\n=== Особенности перечислений ===");

        // Основные методы enum
        System.out.println("Методы перечисления:");
        System.out.println("Day.values(): " + java.util.Arrays.toString(Day.values()));
        System.out.println("Day.MONDAY.name(): " + Day.MONDAY.name());
        System.out.println("Day.MONDAY.ordinal(): " + Day.MONDAY.ordinal());
        System.out.println("Day.valueOf(\"MONDAY\"): " + Day.valueOf("MONDAY"));

        // Сравнение перечислений
        Day day1 = Day.MONDAY;
        Day day2 = Day.MONDAY;
        Day day3 = Day.TUESDAY;

        System.out.println("\nСравнение перечислений:");
        System.out.println("day1 == day2: " + (day1 == day2));
        System.out.println("day1.equals(day2): " + day1.equals(day2));
        System.out.println("day1 == day3: " + (day1 == day3));

        // Использование в коллекциях
        System.out.println("\nИспользование в коллекциях:");
        java.util.EnumSet<Day> weekend = java.util.EnumSet.of(Day.SATURDAY, Day.SUNDAY);
        System.out.println("Выходные дни: " + weekend);

        java.util.EnumMap<Day, String> schedule = new java.util.EnumMap<>(Day.class);
        schedule.put(Day.MONDAY, "Работа");
        schedule.put(Day.FRIDAY, "Подготовка к выходным");
        schedule.put(Day.SATURDAY, "Отдых");
        System.out.println("Расписание: " + schedule);
    }

}