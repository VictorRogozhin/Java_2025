//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ExceptionExample example = new ExceptionExample();

    System.out.println("=== ДЕМОНСТРАЦИЯ ИСКЛЮЧЕНИЙ ===");
    System.out.println("Пример показывает разницу между перехваченным и неперехваченным исключением.\n");

    // 1. Сначала показываем перехваченное исключение
    example.generateHandledException();

    // 2. Демонстрация передачи исключения по стеку вызовов
    System.out.println("\n=== ПЕРЕДАЧА ИСКЛЮЧЕНИЯ ПО СТЕКУ ===");
    try {
        example.methodA();
    } catch (RuntimeException e) {
        System.out.println("Исключение перехвачено в main: " + e.getMessage());
        System.out.println("Стек вызовов:");
        e.printStackTrace();
    }

    // 3. Показываем неперехваченное исключение (аварийная остановка)
    System.out.println("\n=== ГЕНЕРАЦИЯ НЕПЕРЕХВАТЫВАЕМОГО ИСКЛЮЧЕНИЯ ===");
    System.out.println("Следующее исключение НЕ будет перехвачено и приведет к аварийной остановке...\n");

    example.generateUnhandledException();

    // Этот код никогда не выполнится
    System.out.println("Этот текст не будет выведен, так как программа завершится аварийно");
}
