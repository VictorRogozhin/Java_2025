//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ExceptionDemo demo = new ExceptionDemo();

    // 1. Одинаковая обработка разных исключений
    demo.demonstrateMultiCatchSameHandling();

    // 2. Иерархия исключений
    demo.demonstrateExceptionHierarchy();

    // 3. Демонстрация проблемы с multi-catch
    demo.demonstrateMultiCatchProblem();

    // 4. Try-catch-finally
    demo.demonstrateTryCatchFinally();
}
