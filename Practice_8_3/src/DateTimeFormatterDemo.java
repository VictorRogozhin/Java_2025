import java.util.Formatter;
import java.util.Calendar;
import java.util.Date;

public class DateTimeFormatterDemo {

    public void demonstrateTimeSpecifiers() {
        System.out.println("\n=== СПЕЦИФИКАТОРЫ ДАТЫ И ВРЕМЕНИ ===");

        Formatter formatter = new Formatter(System.out);
        Calendar calendar = Calendar.getInstance();
        Date currentDate = new Date();

        // 1. %tH - час (00-23) и %tM - минуты
        formatter.format("1. Текущее время: %tH:%tM%n", calendar, calendar);

        // 2. %tS - секунды и %tL - миллисекунды
        formatter.format("2. Точное время: %tH:%tM:%tS.%tL%n",
                calendar, calendar, calendar, calendar);

        // 3. %tY - год в четырехзначном формате
        formatter.format("3. Текущий год: %tY%n", calendar);

        // 4. %tB - полное название месяца и %td - день месяца
        formatter.format("4. Дата: %td %tB %tY года%n",
                calendar, calendar, calendar);

        // 5. %tA - полное название дня недели
        formatter.format("5. Сегодня: %tA%n", calendar);

        // 6. Комбинированный формат даты и времени
        formatter.format("6. Полная дата: %tA, %td %tB %tY года, %tH:%tM%n",
                calendar, calendar, calendar, calendar, calendar, calendar);

        // 7. Использование с объектом Date
        formatter.format("7. Через Date: %tH:%tM %td.%tm.%tY%n",
                currentDate, currentDate, currentDate, currentDate, currentDate);

        // 8. %tm - месяц в числовом формате
        formatter.format("8. Месяц числом: %tm%n", calendar);

        formatter.close();
    }
}