/**
 * Перечисление математических операций с дополнительными методами
 * Практика #2: Реализация перечисления с дополнительными методами
 */
public enum Operation {
    PLUS("+") {
        public double apply(double x, double y) {
            return x + y;
        }
    },
    MINUS("-") {
        public double apply(double x, double y) {
            return x - y;
        }
    },
    TIMES("*") {
        public double apply(double x, double y) {
            return x * y;
        }
    },
    DIVIDE("/") {
        public double apply(double x, double y) {
            if (y == 0) {
                throw new ArithmeticException("Деление на ноль!");
            }
            return x / y;
        }
    },
    POWER("^") {
        public double apply(double x, double y) {
            return Math.pow(x, y);
        }
    };

    private final String symbol;

    // Конструктор
    Operation(String symbol) {
        this.symbol = symbol;
    }

    // Абстрактный метод, который должен быть реализован каждым элементом
    public abstract double apply(double x, double y);

    // Дополнительный метод для получения символа операции
    public String getSymbol() {
        return symbol;
    }

    // Статический метод для поиска операции по символу
    public static Operation fromSymbol(String symbol) {
        for (Operation op : values()) {
            if (op.symbol.equals(symbol)) {
                return op;
            }
        }
        throw new IllegalArgumentException("Неизвестная операция: " + symbol);
    }

    // Метод для выполнения операции с проверкой
    public double safeApply(double x, double y) {
        try {
            return apply(x, y);
        } catch (ArithmeticException e) {
            System.out.println("Ошибка: " + e.getMessage());
            return Double.NaN;
        }
    }
}