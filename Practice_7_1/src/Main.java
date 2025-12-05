//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    SimpleCalculator calc = new SimpleCalculator();

    // Вызов переопределенного дефолтного метода
    double sum = calc.add(10, 5);
    System.out.println("Сумма: " + sum);

    // Вызов абстрактного метода
    double difference = calc.subtract(10, 5);
    System.out.println("Разность: " + difference);

    // Вызов статического метода напрямую через интерфейс
    double product = Calculator.multiply(10, 5);
    System.out.println("Произведение: " + product);

    // Вызов дефолтного метода без переопределения
    Calculator anotherCalc = new Calculator() {
        @Override
        public double subtract(double a, double b) {
            return a - b;
        }
    };

    double anotherSum = anotherCalc.add(20, 10);
    System.out.println("Сумма через дефолтный метод: " + anotherSum);
}
